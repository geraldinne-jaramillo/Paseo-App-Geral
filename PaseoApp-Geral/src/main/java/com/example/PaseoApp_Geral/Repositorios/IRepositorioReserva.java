package com.example.PaseoApp_Geral.Repositorios;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PaseoApp_Geral.Modelos.Reserva;
@Repository
public interface IRepositorioReserva extends JpaRepository<Reserva, UUID> {
    Optional<Reserva> findByFecha(LocalDateTime fecha);
}
