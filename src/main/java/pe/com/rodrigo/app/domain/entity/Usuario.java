package pe.com.rodrigo.app.domain.entity;

import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;


@Entity
@Table(name = "usuarios")
public class Usuario extends PanacheEntityBase {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank
    @Size(max = 120)
    public String nombre;

    @Email
    @NotBlank
    @Size(max = 40)
    public String email;

    @Size(max = 9)
    public String telefono;

    @NotBlank
    @Size(max = 20)
    public String rol;

    @NotBlank
    public String estado = "ACTIVO";

    public LocalDateTime createdAt = LocalDateTime.now();

}

