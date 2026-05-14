package com.example.PaseoApp_Geral.Controladores;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.UUID;

import com.example.PaseoApp_Geral.Modelos.Espacio;
import com.example.PaseoApp_Geral.Servicios.EspacioServicio;

@RestController
@RequestMapping("/paseoapi/v1/espacios")
public class EspacioControlador {

    @Autowired
    EspacioServicio servicio;

    @PostMapping
    public ResponseEntity<Espacio> controlarGuardado (@RequestBody Espacio datos) {
        return ResponseEntity.status(HttpStatus.CREATED).body(this.servicio.guardarEspacioEnBD(datos));
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Espacio> controlarModificado (@RequestBody Espacio datos, @PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.modificarEspacioEnBD(datos, id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> controlarEliminado (@PathVariable UUID id) {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.eliminarEspacioEnBD(id));
    }

    @GetMapping
    public ResponseEntity<?> controlarBusqueda () {
        return ResponseEntity.status(HttpStatus.OK).body(this.servicio.buscarEspaciosEnBD());
    }
 
}
