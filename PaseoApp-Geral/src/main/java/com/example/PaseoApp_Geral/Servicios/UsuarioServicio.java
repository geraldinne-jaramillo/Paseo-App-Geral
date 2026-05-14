package com.example.PaseoApp_Geral.Servicios;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.PaseoApp_Geral.Modelos.Usuarios;
import com.example.PaseoApp_Geral.Repositorios.IRepositorioUsuario;

@Service
public class UsuarioServicio {
    //Aquí se activan las consultas a la base de datos, es decir, se inyecta el repositorio para poder usarlo en este servicio
    //Inyectando una dependencia al repositorio de usuario

    //1 mala práctica: 
    @Autowired
    private IRepositorioUsuario repositorioUsuario;

    public Usuarios guardarUsuarioEnBD (Usuarios datos) {
        //Validar que los datos se envían y si los datos cumplen las reglas de negocio, por ejemplo, validar que el id no se repita,
        //Si la regla no se cumple, se hace una exepción.
        //Guardar los datos en BD con ayuda del repositorio,

        //Condicones lógicas para validar datos a guardar: 

        //1. Validar que el correo a registrar no se haya guardado previamente 
        if (repositorioUsuario.findByCorreo(datos.getCorreo()).isPresent()) { 
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "Ya existe un usuario registrado con este correo"
            );
        }
        //2. Validar que el nombre del usuario no esté vacío o en blanco
        if (datos.getNombres().isEmpty() || datos.getNombres().isBlank()) {
            throw new ResponseStatusException (
                HttpStatus.BAD_REQUEST, "El nombre del usuario es obligatorio"
            );
        }

        //3. Validar que la contraseña tenga al menos 6 caracteres
        if (datos.getContraseña().length()<6) {
            throw new ResponseStatusException (
                HttpStatus.BAD_REQUEST, "La contraseña debe tener al menos 6 caracteres"
            );
        }

        //Si paso la zona de validaciones, procedo a preparar la receta (Ejecuto la query que se necesita).
        return this.repositorioUsuario.save(datos);
    }

    public Usuarios modificarUsuarioEnBD (Usuarios datos, UUID id) {
        //Validar que los datos se envían y si estos cumplen con las reglas de negocio, sino, se hace una exepción.
        //Modificar los datos en BD con ayuda del repositorio

        //1. Verificar que el usuario existe en BD
        Optional<Usuarios> usuarioBuscado = this.repositorioUsuario.findById(id);
        if (! usuarioBuscado.isEmpty()) {
            throw new ResponseStatusException (
                HttpStatus.NOT_FOUND,
                "El usuario no fue encontrado en la base de datos"
            );
        }
        Usuarios usuarioEncontrado = usuarioBuscado.get();

        //2. Validar la información nueva que me  manda el cliente
        if (datos.getNombres().isEmpty() || datos.getNombres().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Verifica el nombre ingresado"
            );
        }

        //3. Ejecutar el nuevo guardado y retornar
        usuarioEncontrado.setNombres(datos.getNombres());
        return this.repositorioUsuario.save(usuarioEncontrado);

    }

    public boolean eliminarUsuarioEnBD (UUID id) {
        //Buscar y validar si el ID que me envían existe en la BD, sino, se hace una exepción.
        //Eliminar un registro en la BD.

        Optional<Usuarios> usuarioBuscado = this.repositorioUsuario.findById(id);
        if (usuarioBuscado.isEmpty()) {
            throw new ResponseStatusException (
                HttpStatus.NOT_FOUND,
                "El usuario que quieres eliminar, no existe en BD"
            );
        }
        this.repositorioUsuario.deleteById(id);
        return true;
    }

    public List<Usuarios> buscarUsuariosEnBD () {
        //*** Dependiendo del parámetro de búsqueda debo implementar validaciones.
        //Devuelvo los usuarios o usuario que encuentre en la BD.
        List<Usuarios> UsuariosEncontrados = this.repositorioUsuario.findAll();
        return UsuariosEncontrados;
    }
}
