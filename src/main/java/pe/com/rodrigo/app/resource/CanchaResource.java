package pe.com.rodrigo.app.resource;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import pe.com.rodrigo.app.domain.entity.Cancha;
import pe.com.rodrigo.app.service.CanchaService;

import java.util.List;

@Path("/api/canchas")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CanchaResource {
    @Inject
    CanchaService service;

    @GET
    public List<Cancha> listarCanchas() {
        return service.listarCanchas();
    }

    @GET
    @Path("/{id}")
    public Cancha obtenerCancha(@PathParam("id") Long id) {
        return service.obtenerCancha(id);
    }

    @POST
    public Cancha crearCancha(@Valid Cancha cancha) {
        return service.crearCancha(cancha);
    }

    @PUT
    @Path("/{id}")
    public Cancha actualizarCancha(@PathParam("id") Long id, @Valid Cancha cancha) {
        return service.actualizarCancha(id, cancha);
    }

    @DELETE
    @Path("/{id}")
    public void eliminarCancha(@PathParam("id") Long id) {
        service.eliminarCancha(id);
    }
}

