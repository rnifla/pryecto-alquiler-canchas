package pe.com.rodrigo.app.domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "canchas")
public class Cancha extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank
    @Size(max = 120)
    public String nombre;

    @NotNull
    @Enumerated(EnumType.STRING)
    public TipoCancha tipo;

    @Size(max = 255)
    public String direccion;

    @NotNull
    public BigDecimal precioPorHora; // En moneda local

    @NotBlank
    public String estado = "ACTIVA";

    public LocalDateTime createdAt = LocalDateTime.now();
}


