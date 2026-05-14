package com.example.PaseoApp_Geral.Repositorios;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.PaseoApp_Geral.Modelos.Usuarios;

@Repository
public interface IRepositorioUsuario extends JpaRepository <Usuarios, UUID> {
    //Aquí se crean las consultas a la base de datos (recetas), es decir, los métodos que se van a usar 
    //(guardar, leer, modificar, eliminar).

    Optional<Usuarios> findByCorreo(String correo);
}
