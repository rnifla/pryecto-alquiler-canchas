package pe.com.rodrigo.app.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.com.rodrigo.app.domain.entity.EstadoReserva;
import pe.com.rodrigo.app.domain.entity.Reserva;

import java.time.LocalDate;
import java.time.LocalTime;

@ApplicationScoped
public class ReservaRepository implements PanacheRepository<Reserva> {

    public long contarSolapadas(Long canchaId, LocalDate fecha, LocalTime inicio, LocalTime fin) {
        return count("cancha.id = ?1 and fecha = ?2 and estado <> ?3 and horaInicio < ?4 and horaFin > ?5",
                canchaId, fecha, EstadoReserva.CANCELADA, fin, inicio);
    }
}

