package com.clinica.repositories;

import com.clinica.models.Medico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IMedicoRepositorio extends JpaRepository<Medico, Integer> {
}
