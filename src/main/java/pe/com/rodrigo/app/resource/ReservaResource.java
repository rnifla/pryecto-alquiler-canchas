package pe.com.rodrigo.app.resource;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import pe.com.rodrigo.app.domain.dto.ReservaCreateDTO;
import pe.com.rodrigo.app.domain.dto.ReservaDTO;
import pe.com.rodrigo.app.domain.entity.Reserva;
import pe.com.rodrigo.app.service.ReservaService;

import java.util.List;

@Path("/api/reservas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ReservaResource {
    @Inject
    ReservaService service;

    @GET
    public List<ReservaDTO> listarReservas() {
        return service.listarReservas().stream().map(reserva -> {
            ReservaDTO resertaDto = new ReservaDTO();
            resertaDto.id = reserva.id;
            resertaDto.usuarioId = reserva.usuario.id;
            resertaDto.canchaId = reserva.cancha.id;
            resertaDto.canchaNombre = reserva.cancha.nombre;
            resertaDto.fecha = reserva.fecha;
            resertaDto.horaInicio = reserva.horaInicio;
            resertaDto.horaFin = reserva.horaFin;
            resertaDto.estado = reserva.estado;
            resertaDto.montoTotal = reserva.montoTotal;
            return resertaDto;
        }).toList();
    }

    @GET
    @Path("/{id}")
    public ReservaDTO obtenerReserva(@PathParam("id") Long id) {
        Reserva reserva = service.obtenerReserva(id);
        ReservaDTO reservaDTO = new ReservaDTO();
        reservaDTO.id = reserva.id;
        reservaDTO.usuarioId = reserva.usuario.id;
        reservaDTO.canchaId = reserva.cancha.id;
        reservaDTO.canchaNombre = reserva.cancha.nombre;
        reservaDTO.fecha = reserva.fecha;
        reservaDTO.horaInicio = reserva.horaInicio;
        reservaDTO.horaFin = reserva.horaFin;
        reservaDTO.estado = reserva.estado;
        reservaDTO.montoTotal = reserva.montoTotal;
        return reservaDTO;
    }

    @POST
    public ReservaDTO crearReserva(@Valid ReservaCreateDTO req) {
        Reserva reserva = service.crearReserva(req);
        ReservaDTO reservaDTO = new ReservaDTO();
        reservaDTO.id = reserva.id;
        reservaDTO.usuarioId = reserva.usuario.id;
        reservaDTO.canchaId = reserva.cancha.id;
        reservaDTO.canchaNombre = reserva.cancha.nombre;
        reservaDTO.fecha = reserva.fecha;
        reservaDTO.horaInicio = reserva.horaInicio;
        reservaDTO.horaFin = reserva.horaFin;
        reservaDTO.estado = reserva.estado;
        reservaDTO.montoTotal = reserva.montoTotal;
        return reservaDTO;
    }

    @PATCH
    @Path("/{id}/confirmar")
    public ReservaDTO confirmarReserva(@PathParam("id") Long id) {
        Reserva reserva = service.confirmarReserva(id);
        ReservaDTO reservaDTO = new ReservaDTO();
        reservaDTO.id = reserva.id;
        reservaDTO.usuarioId = reserva.usuario.id;
        reservaDTO.canchaId = reserva.cancha.id;
        reservaDTO.canchaNombre = reserva.cancha.nombre;
        reservaDTO.fecha = reserva.fecha;
        reservaDTO.horaInicio = reserva.horaInicio;
        reservaDTO.horaFin = reserva.horaFin;
        reservaDTO.estado = reserva.estado;
        reservaDTO.montoTotal = reserva.montoTotal;
        return reservaDTO;
    }

    @PATCH
    @Path("/{id}/cancelar")
    public ReservaDTO cancelarReserva(@PathParam("id") Long id) {
        Reserva reserva = service.cancelarReserva(id);
        ReservaDTO reservaDTO = new ReservaDTO();
        reservaDTO.id = reserva.id;
        reservaDTO.usuarioId = reserva.usuario.id;
        reservaDTO.canchaId = reserva.cancha.id;
        reservaDTO.canchaNombre = reserva.cancha.nombre;
        reservaDTO.fecha = reserva.fecha;
        reservaDTO.horaInicio = reserva.horaInicio;
        reservaDTO.horaFin = reserva.horaFin;
        reservaDTO.estado = reserva.estado;
        reservaDTO.montoTotal = reserva.montoTotal;
        return reservaDTO;
    }

    @PUT
    @Path("/{id}/reprogramar")
    public ReservaDTO reprogramarReserva(@PathParam("id") Long id, @Valid ReservaCreateDTO cambio) {
        Reserva reserva = service.reprogramarReserva(id, cambio);
        ReservaDTO reservaDTO = new ReservaDTO();
        reservaDTO.id = reserva.id;
        reservaDTO.usuarioId = reserva.usuario.id;
        reservaDTO.canchaId = reserva.cancha.id;
        reservaDTO.canchaNombre = reserva.cancha.nombre;
        reservaDTO.fecha = reserva.fecha;
        reservaDTO.horaInicio = reserva.horaInicio;
        reservaDTO.horaFin = reserva.horaFin;
        reservaDTO.estado = reserva.estado;
        reservaDTO.montoTotal = reserva.montoTotal;
        return reservaDTO;
    }
}

