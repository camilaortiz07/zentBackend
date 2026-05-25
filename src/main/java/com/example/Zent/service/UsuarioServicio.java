package com.example.Zent.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.Zent.modelos.Usuario;
import com.example.Zent.repository.IUsuarioRepositorio;

@Service
public class UsuarioServicio {
    @Autowired
    private IUsuarioRepositorio usuarioRepositorio;

    //funcion para guardar un usuario (registro)
    public Usuario guardarUsuario(Usuario datosUsuario) {
        if (datosUsuario.getNombres() == null || datosUsuario.getNombres().isEmpty() || datosUsuario.getNombres().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el nombre de usuario es obligatorio");
        }
        if (datosUsuario.getDocumento() == null || datosUsuario.getDocumento().length() < 6) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el documento debe tener mas de 6 caracteres");
        }
        if (datosUsuario.getCorreo() == null || datosUsuario.getCorreo().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, el correo es obligatorio");
        }
        if (datosUsuario.getContrasena() == null || datosUsuario.getContrasena().length() < 4) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Apreciado usuario, la contraseña debe tener al menos 4 caracteres");
        }
        //verificar que el correo no esté ya registrado
        if (usuarioRepositorio.findByCorreo(datosUsuario.getCorreo()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Ya existe un usuario con ese correo");
        }
        return usuarioRepositorio.save(datosUsuario);
    }

    //funcion para iniciar sesión
    public Usuario login(String correo, String contrasena) {
        if (correo == null || correo.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El correo es obligatorio");
        }
        if (contrasena == null || contrasena.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "La contraseña es obligatoria");
        }
        return usuarioRepositorio.findByCorreoAndContrasena(correo, contrasena)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Correo o contraseña incorrectos"));
    }

    //funcion para listar todos los usuarios
    public List<Usuario> listar_Usuarios() {
        return usuarioRepositorio.findAll();
    }

    //funcion para modificar un usuario
    public Usuario modificar_Usuario(Integer id, Usuario datosNuevos) {
        Optional<Usuario> usuario_que_busco = usuarioRepositorio.findById(id);
        if (usuario_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario no encontrado");
        } else {
            Usuario usuario_encontrado = usuario_que_busco.get();
            usuario_encontrado.setNombres(datosNuevos.getNombres());
            usuario_encontrado.setTipoDocumento(datosNuevos.getTipoDocumento());
            usuario_encontrado.setTelefono(datosNuevos.getTelefono());
            if (datosNuevos.getContrasena() != null && !datosNuevos.getContrasena().isBlank()) {
                usuario_encontrado.setContrasena(datosNuevos.getContrasena());
            }
            return usuarioRepositorio.save(usuario_encontrado);
        }
    }

    //funcion para eliminar un usuario por id
    public boolean eliminar_usuario_por_id(Integer id) {
        Optional<Usuario> usuario_que_busco = usuarioRepositorio.findById(id);
        if (usuario_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario no encontrado");
        } else {
            usuarioRepositorio.deleteById(id);
            return true;
        }
    }

    //funcion para buscar un usuario por id
    public Usuario buscar_usuario_por_id(Integer id) {
        Optional<Usuario> usuario_que_busco = usuarioRepositorio.findById(id);
        if (usuario_que_busco.isEmpty()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuario no encontrado");
        } else {
            return usuario_que_busco.get();
        }
    }
}
