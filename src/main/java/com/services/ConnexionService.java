package com.services;

import com.database.repository.UtilisateursRepository;
import com.dto.LoginRequest;
import com.model.Utilisateur;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class ConnexionService {

    private UtilisateursRepository utilisateursRepository;

    public Utilisateur login(LoginRequest loginRequest) throws Exception{
            Utilisateur user = Utilisateur.toUtilisateur(utilisateursRepository.findByEmail(loginRequest.email()));
            if (loginRequest.password().equals(user.getPassword())){
                return user;
            }
            throw new Exception();
        }
}
