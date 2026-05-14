package com.example.PaseoApp_Geral.Servicios;

import java.util.UUID;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.PaseoApp_Geral.Modelos.Reserva;
import com.example.PaseoApp_Geral.Repositorios.IRepositorioReserva;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

@Service
public class ReservaServicio {
    //Aquí se activan las consultas a la base de datos, es decir, se inyecta el repositorio para poder usarlo en este servicio
    //Inyectando una dependencia al repositorio de usuario

    //1 mala práctica:
    @Autowired
    private IRepositorioReserva repositorioReserva;

    public Reserva guardarReservaEnBD (Reserva datos) {

        //Validar que la fecha sea actual o futura 
        if (datos.getFecha().isBefore(java.time.LocalDateTime.now())) {
            throw new ResponseStatusException (
                HttpStatus.BAD_REQUEST,
            "La fecha de la reserva debe ser actual o futura"
            );
        }

        //Validar que el tiempo de reserva no esté vacío
        if (datos.getTiempo() == null) {
            throw new ResponseStatusException (
                HttpStatus.BAD_REQUEST,
                "El tiempo de reserva es obligatorio"
            );
        }

        //Si paso la zona de validaciones, procedo a preparar la receta (Ejecuto la query que se necesita).
        return this.repositorioReserva.save(datos);
    }

    public Reserva modificarReservaEnBD (Reserva datos, UUID id) {
        //1. Verificar que el espacio existe en BD
        Optional<Reserva> reservaBuscada = this.repositorioReserva.findById(id);
        if (! reservaBuscada.isEmpty()) {
            throw new ResponseStatusException (
                HttpStatus.BAD_REQUEST,
                "La reserva no fue encontrada en la base de datos"
            );
        }
        Reserva reservaEncontrada = reservaBuscada.get();

        //2. Validar la información nueva que me  manda el cliente
        if (datos.getFecha() != null && datos.getFecha().isBefore(java.time.LocalDateTime.now())) {
            throw new ResponseStatusException (
                HttpStatus.BAD_REQUEST,
                "La fecha de la reserva debe ser actual o futura"
            ); 
        }
        
        //3. Ejecutar el nuevo guardado y retornar
        reservaEncontrada.setFecha(datos.getFecha());
        return this.repositorioReserva.save(reservaEncontrada);
        
    }

    public boolean eliminarReservaEnBD (UUID id) {
        Optional<Reserva> reservaBuscada = this.repositorioReserva.findById(id);
        if (reservaBuscada.isEmpty()) {
            throw new ResponseStatusException (
                HttpStatus.NOT_FOUND,
                "La reserva no fue encontrada en la base de datos"
            );
        }
        this.repositorioReserva.deleteById(id);
        return true;
    }

    public List<Reserva> buscarReservasEnBD () {
        List<Reserva> ReservaEncontrada = this.repositorioReserva.findAll();
        return ReservaEncontrada;
    }

}
