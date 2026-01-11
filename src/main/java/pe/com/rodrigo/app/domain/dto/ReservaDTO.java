package pe.com.rodrigo.app.domain.dto;

import pe.com.rodrigo.app.domain.entity.EstadoReserva;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public class ReservaDTO {
    public Long id;
    public Long usuarioId;
    public Long canchaId;
    public String canchaNombre;
    public LocalDate fecha;
    public LocalTime horaInicio;
    public LocalTime horaFin;
    public EstadoReserva estado;
    public BigDecimal montoTotal;
}

