package com.example.PaseoApp_Geral.Controladores;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import com.example.PaseoApp_Geral.Modelos.Usuarios;
import com.example.PaseoApp_Geral.Servicios.UsuarioServicio;
import java.util.UUID;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/paseoapi/v1/usuarios")
public class UsuarioControlador {
    //Por cada servicio ofrecido, configuro una función controladora 

    @Autowired
    UsuarioServicio servicio;

    //Función controladora para guardar un usuario
    @PostMapping
    public ResponseEntity<Usuarios> controlarGuardado (@RequestBody Usuarios datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.servicio.guardarUsuarioEnBD(datos));
    }

    //Función controladora para modificar un usuario
    @PutMapping("/{id}")
    public ResponseEntity<Usuarios> controlarModificado (@RequestBody Usuarios datos, @PathVariable UUID id) {
         return ResponseEntity.status(HttpStatus.OK).body(this.servicio.modificarUsuarioEnBD(datos, id));
    }

    //Función controladora para eliminar un usuario
    @DeleteMapping("/{id}")
    public ResponseEntity<?> controlarEliminado (@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.eliminarUsuarioEnBD(id));
    }

    //Función controladora para buscar todos los usuarios
    //El ? dentro de <> es que mande cualquier cosa -> Eso es malo 
    @GetMapping
    public ResponseEntity<?> controlarBusqueda () {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarUsuariosEnBD());
    }
}
