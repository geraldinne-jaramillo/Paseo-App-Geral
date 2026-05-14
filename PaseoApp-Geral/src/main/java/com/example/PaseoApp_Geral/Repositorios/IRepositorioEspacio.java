package com.example.PaseoApp_Geral.Repositorios;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PaseoApp_Geral.Modelos.Espacio;

@Repository
public interface IRepositorioEspacio extends JpaRepository <Espacio, UUID> {
    Optional<Espacio> findByNombre(String nombre);
}
