package pe.com.rodrigo.app.domain.entity;


import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "reservas")
public class Reserva extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "usuario_id", nullable = false)
    public Usuario usuario;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cancha_id", nullable = false)
    public Cancha cancha;

    @NotNull
    public LocalDate fecha;

    @NotNull
    public LocalTime horaInicio;

    @NotNull
    public LocalTime horaFin;

    @NotNull
    @Enumerated(EnumType.STRING)
    public EstadoReserva estado = EstadoReserva.PENDIENTE;

    @NotNull
    public BigDecimal montoTotal;

    public LocalDate createdAt = LocalDate.now();
}

