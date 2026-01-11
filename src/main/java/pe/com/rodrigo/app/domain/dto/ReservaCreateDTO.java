package pe.com.rodrigo.app.domain.dto;

import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaCreateDTO {
    public Long usuarioId;
    public Long canchaId;
    public LocalDate fecha;
    public LocalTime horaInicio;
    public LocalTime horaFin;
}

