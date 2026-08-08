package com.model;

import com.database.entity.UtilisateurEntity;
import lombok.Getter;

import java.util.Optional;

@Getter
public class Utilisateur {
    private String nom;

    private String prenom;

    private String password;

    private String email;

    public Utilisateur(String nom, String prenom, String password, String mail) {
        this.nom = nom;
        this.prenom = prenom;
        this.password = password;
        this.email = mail;
    }

    public static Utilisateur toUtilisateur(Optional<UtilisateurEntity> utilisateurEntity) throws Exception {
        if (utilisateurEntity.isPresent()) {
            return new Utilisateur(utilisateurEntity.get().getNom(), utilisateurEntity.get().getPrenom(), utilisateurEntity.get().getPassword(), utilisateurEntity.get().getEmail());
        }
        throw new Exception();
    }
}
