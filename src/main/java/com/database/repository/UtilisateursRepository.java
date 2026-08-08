package com.database.repository;

import com.database.entity.UtilisateurEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UtilisateursRepository extends JpaRepository<UtilisateurEntity, Long> {

    Optional<UtilisateurEntity> findByEmail(String email);
}
