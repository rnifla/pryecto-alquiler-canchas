package pe.com.rodrigo.app.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import pe.com.rodrigo.app.domain.entity.Usuario;
import pe.com.rodrigo.app.exception.ApiException;
import pe.com.rodrigo.app.exception.NotFoundException;
import pe.com.rodrigo.app.repository.UsuarioRepository;

import java.util.List;

@ApplicationScoped
public class UsuarioService {
    @Inject
    UsuarioRepository usuarioRepository;

    public List<Usuario> listar() { return usuarioRepository.listAll(); }

    public Usuario obtenerUsuario(Long id) {
        return usuarioRepository.findByIdOptional(id).orElseThrow(() -> new NotFoundException("Usuario no encontrado"));
    }

    @Transactional
    public Usuario crearUsuario(Usuario usuario) {
        if (usuarioRepository.find("email", usuario.email).firstResult() != null) throw new ApiException("Email ya registrado");
        usuarioRepository.persist(usuario);
        return usuario;
    }

    @Transactional
    public Usuario actualizarUsuario(Long id, Usuario datos) {
        Usuario usuario = obtenerUsuario(id);
        usuario.nombre = datos.nombre;
        usuario.telefono = datos.telefono;
        usuario.rol = datos.rol;
        usuario.estado = datos.estado;
        return usuario;
    }

    @Transactional
    public void eliminarUsuario(Long id) {
        Usuario usuario = obtenerUsuario(id);
        usuario.estado = "INACTIVO";
    }
}

