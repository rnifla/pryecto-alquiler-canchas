package pe.com.rodrigo.app.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.com.rodrigo.app.domain.dto.ReservaCreateDTO;
import pe.com.rodrigo.app.domain.entity.Cancha;
import pe.com.rodrigo.app.domain.entity.EstadoReserva;
import pe.com.rodrigo.app.domain.entity.Reserva;
import pe.com.rodrigo.app.domain.entity.Usuario;
import pe.com.rodrigo.app.exception.ApiException;
import pe.com.rodrigo.app.exception.NotFoundException;
import pe.com.rodrigo.app.repository.CanchaRepository;
import pe.com.rodrigo.app.repository.ReservaRepository;
import pe.com.rodrigo.app.repository.UsuarioRepository;

import java.math.BigDecimal;
import java.time.Duration;
import java.util.List;

@ApplicationScoped
public class ReservaService {
    @Inject
    ReservaRepository reservaRepository;
    @Inject
    UsuarioRepository usuarioRepository;
    @Inject
    CanchaRepository canchaRepository;

    public List<Reserva> listarReservas() { return reservaRepository.listAll(); }

    public Reserva obtenerReserva(Long id) {
        return reservaRepository.findByIdOptional(id).orElseThrow(() -> new NotFoundException("Reserva no encontrada"));
    }

    @Transactional
    public Reserva crearReserva(ReservaCreateDTO reservaCreate) {
        Usuario usuario = usuarioRepository.findByIdOptional(reservaCreate.usuarioId)
                .orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
        Cancha cancha = canchaRepository.findByIdOptional(reservaCreate.canchaId)
                .orElseThrow(() -> new NotFoundException("Cancha no encontrada"));

        if (!"ACTIVA".equalsIgnoreCase(cancha.estado))
            throw new ApiException("La cancha no está activa");
        if (!"ACTIVO".equalsIgnoreCase(usuario.estado))
            throw new ApiException("El usuario no está activo");
        if (reservaCreate.horaFin.isBefore(reservaCreate.horaInicio) || reservaCreate.horaFin.equals(reservaCreate.horaInicio))
            throw new ApiException("El intervalo de tiempo es inválido");

        long solapadas = reservaRepository.contarSolapadas(cancha.id, reservaCreate.fecha, reservaCreate.horaInicio, reservaCreate.horaFin);
        if (solapadas > 0) throw new ApiException("Existe una reserva en ese horario");

        Reserva reserva = new Reserva();
        reserva.usuario = usuario;
        reserva.cancha = cancha;
        reserva.fecha = reservaCreate.fecha;
        reserva.horaInicio = reservaCreate.horaInicio;
        reserva.horaFin = reservaCreate.horaFin;
        reserva.estado = EstadoReserva.PENDIENTE;

        long minutos = Duration.between(reservaCreate.horaInicio, reservaCreate.horaFin).toMinutes();
        BigDecimal horas = BigDecimal.valueOf(minutos).divide(BigDecimal.valueOf(60), 2, java.math.RoundingMode.HALF_UP);
        reserva.montoTotal = cancha.precioPorHora.multiply(horas);

        reservaRepository.persist(reserva);
        return reserva;
    }

    @Transactional
    public Reserva confirmarReserva(Long id) {
        Reserva reserva = obtenerReserva(id);
        if (reserva.estado == EstadoReserva.CANCELADA) throw new ApiException("La reserva está cancelada");
        reserva.estado = EstadoReserva.CONFIRMADA;
        return reserva;
    }

    @Transactional
    public Reserva cancelarReserva(Long id) {
        Reserva reserva = obtenerReserva(id);
        reserva.estado = EstadoReserva.CANCELADA;
        return reserva;
    }

    @Transactional
    public Reserva reprogramarReserva(Long id, ReservaCreateDTO cambio) {
        Reserva reserva = obtenerReserva(id);
        if (reserva.estado == EstadoReserva.CANCELADA) throw new ApiException("No se puede reprogramar una reserva cancelada");

        if (cambio.horaFin.isBefore(cambio.horaInicio) || cambio.horaFin.equals(cambio.horaInicio))
            throw new ApiException("Intervalo inválido");

        long solapadas = reservaRepository.contarSolapadas(reserva.cancha.id, cambio.fecha, cambio.horaInicio, cambio.horaFin);
        if (solapadas > 0) throw new ApiException("Solapamiento detectado");

        reserva.fecha = cambio.fecha;
        reserva.horaInicio = cambio.horaInicio;
        reserva.horaFin = cambio.horaFin;

        long minutos = java.time.Duration.between(cambio.horaInicio, cambio.horaFin).toMinutes();
        java.math.BigDecimal horas = java.math.BigDecimal.valueOf(minutos)
                .divide(java.math.BigDecimal.valueOf(60), 2, java.math.RoundingMode.HALF_UP);
        reserva.montoTotal = reserva.cancha.precioPorHora.multiply(horas);
        reserva.estado = EstadoReserva.PENDIENTE;
        return reserva;
    }
}

