package com.example.Zent.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Zent.modelos.Usuario;
import com.example.Zent.modelos.utils.TipoDeEstado;
import com.example.Zent.modelos.utils.TipoDocumento;


@Repository
public interface IUsuarioRepositorio extends JpaRepository<Usuario, Integer> {

    List<Usuario> findByNombres(String nombres);
    List<Usuario> findByTipoDocumento(TipoDocumento tipoDocumento);
    List<Usuario> findByDocumento(String documento);
    List<Usuario> findByEdad(Integer edad);
    List<Usuario> findByEstado(TipoDeEstado estado);

    //para el login
    Optional<Usuario> findByCorreo(String correo);
    Optional<Usuario> findByCorreoAndContrasena(String correo, String contrasena);
}
