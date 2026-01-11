package pe.com.rodrigo.app.repository;

import io.quarkus.hibernate.orm.panache.PanacheRepository;
import jakarta.enterprise.context.ApplicationScoped;
import pe.com.rodrigo.app.domain.entity.Cancha;

@ApplicationScoped
public class CanchaRepository implements PanacheRepository<Cancha> { }

