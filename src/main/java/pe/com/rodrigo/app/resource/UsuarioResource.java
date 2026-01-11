package pe.com.rodrigo.app.resource;

import jakarta.inject.Inject;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import pe.com.rodrigo.app.domain.entity.Usuario;
import pe.com.rodrigo.app.service.UsuarioService;

import java.util.List;

@Path("/api/usuarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {
    @Inject
    UsuarioService service;

    @GET
    public List<Usuario> listarUsuarios() {
        return service.listar();
    }

    @GET
    @Path("/{id}")
    public Usuario obtenerUsuario(@PathParam("id") Long id) {
        return service.obtenerUsuario(id);
    }

    @POST
    public Usuario crearUsuario(@Valid Usuario usuario) {
        return service.crearUsuario(usuario);
    }

    @PUT
    @Path("/{id}")
    public Usuario actualizarUsuario(@PathParam("id") Long id, @Valid Usuario usuario) {
        return service.actualizarUsuario(id, usuario);
    }

    @DELETE
    @Path("/{id}")
    public void eliminarUsuario(@PathParam("id") Long id) {
        service.eliminarUsuario(id);
    }
}

