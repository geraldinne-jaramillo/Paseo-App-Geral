package com.example.PaseoApp_Geral.Servicios;

import java.util.UUID;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.PaseoApp_Geral.Modelos.Espacio;
import com.example.PaseoApp_Geral.Repositorios.IRepositorioEspacio;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EspacioServicio {

    // Inyección por constructor: Recomendado por Spring sobre @Autowired en campos

    @Autowired
    private IRepositorioEspacio repositorioEspacio;

    // 1. GUARDAR ESPACIO
    public Espacio guardarEspacioEnBD(Espacio datos) {
        // Validar que el aforo sea mayor a 0
        if (datos.getAforo() == null || datos.getAforo() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El campo aforo debe ser mayor a 0"
            );
        }

        // Validar que el nombre no esté vacío o nulo
        if (datos.getNombre() == null || datos.getNombre().isBlank()) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST, "El campo nombre es obligatorio"
            );
        }

      return this.repositorioEspacio.save(datos);
    }

    // 2. MODIFICAR ESPACIO
    public Espacio modificarEspacioEnBD(Espacio datos, UUID id) {
        // Buscamos el espacio por ID
        Optional<Espacio> espacioBuscado = this.repositorioEspacio.findById(id);
        // Si NO existe (isEmpty), lanzamos el error
        if (espacioBuscado.isEmpty()) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, // 404 es más preciso que 400 aquí
                "El espacio no fue encontrado en la base de datos"
            );
        }

        // Si llegamos aquí, el espacio existe. Lo extraemos.
        Espacio espacioEncontrado = espacioBuscado.get();

        // Validamos la nueva información de aforo antes de setear
        if (datos.getAforo() == null || datos.getAforo() <= 0) {
            throw new ResponseStatusException(
                HttpStatus.BAD_REQUEST,
                "Verifica que el campo aforo sea mayor a 0"
            );
        }

        // Actualizamos los campos necesarios
        espacioEncontrado.setAforo(datos.getAforo());

        // Guardamos los cambios
        return this.repositorioEspacio.save(espacioEncontrado);
    }

    // 3. ELIMINAR ESPACIO
    public boolean eliminarEspacioEnBD(UUID id) {
        Optional<Espacio> espacioBuscado = this.repositorioEspacio.findById(id);
        if (espacioBuscado.isEmpty()) {
            throw new ResponseStatusException (
                HttpStatus.NOT_FOUND,
                "El espacio no fue encontrado en la base de datos"
            );

        }
        this.repositorioEspacio.deleteById(id);
       return true;
    }

    // 4. BUSCAR TODOS LOS ESPACIOS
    public List<Espacio> buscarEspaciosEnBD() {
        List<Espacio> espacioEncontrado = this.repositorioEspacio.findAll();
        return espacioEncontrado;
    }
}   
