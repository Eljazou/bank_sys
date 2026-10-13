package com.example.bank_sys.projection;

import org.springframework.data.rest.core.config.Projection;
import com.example.bank_sys.entity.Compte;

@Projection(name = "compteResume", types = Compte.class)
public interface CompteProjection {
    String getNumeroCompte();
    String getNom();
    String getPrenom();
    double getSolde();
}