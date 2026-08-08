package com.database.entity;

import jakarta.persistence.*;
import lombok.Getter;

@Entity
@Table(name = "utilisateurs", schema = "nsm_sch")
@Getter
public class UtilisateurEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nom;

    private String prenom;

    private String email;

    private String password;

}
