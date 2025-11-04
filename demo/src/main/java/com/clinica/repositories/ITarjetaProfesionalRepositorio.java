package com.clinica.repositories;

import com.clinica.models.TarjetaProfesional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ITarjetaProfesionalRepositorio extends JpaRepository<TarjetaProfesional, Integer> {
}
