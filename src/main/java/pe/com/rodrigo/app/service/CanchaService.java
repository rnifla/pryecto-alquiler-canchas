package pe.com.rodrigo.app.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.com.rodrigo.app.domain.entity.Cancha;
import pe.com.rodrigo.app.exception.NotFoundException;
import pe.com.rodrigo.app.repository.CanchaRepository;

import java.util.List;

@ApplicationScoped
public class CanchaService {
    @Inject
    CanchaRepository repository;

    public List<Cancha> listarCanchas() { return repository.listAll(); }

    public Cancha obtenerCancha(Long id) {
        return repository.findByIdOptional(id).orElseThrow(() -> new NotFoundException("Cancha no encontrada"));
    }

    @Transactional
    public Cancha crearCancha(Cancha cancha) {
        repository.persist(cancha);
        return cancha;
    }

    @Transactional
    public Cancha actualizarCancha(Long id, Cancha datos) {
        Cancha cancha = obtenerCancha(id);
        cancha.nombre = datos.nombre;
        cancha.tipo = datos.tipo;
        cancha.direccion = datos.direccion;
        cancha.precioPorHora = datos.precioPorHora;
        cancha.estado = datos.estado;
        return cancha;
    }

    @Transactional
    public void eliminarCancha(Long id) {
        Cancha cancha = obtenerCancha(id);
        cancha.estado = "INACTIVA";
    }
}

