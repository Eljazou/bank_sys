package com.example.bank_sys.mapper;


import com.example.bank_sys.dto.CompteDTO;
import com.example.bank_sys.entity.Compte;
import org.springframework.stereotype.Component;

@Component
public class CompteMapper {

    public CompteDTO toDTO(Compte c){
        CompteDTO dto = new CompteDTO();
        dto.setNumeroCompte(c.getNumeroCompte());
        dto.setPrenom(c.getPrenom());
        dto.setNom(c.getNom());
        dto.setEmail(c.getEmail());
        dto.setSolde(c.getSolde());
        dto.setType(c.getType());
        return dto;
    }

    public Compte toEntity(CompteDTO dto){
        Compte c = new Compte();
        c.setPrenom(dto.getPrenom());
        c.setNom(dto.getNom());
        c.setEmail(dto.getEmail());
        c.setSolde(dto.getSolde());
        c.setType(dto.getType());
        return c;
    }

}
