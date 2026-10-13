package com.example.bank_sys.dto;


import com.example.bank_sys.enums.AccountType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CompteDTO {
    private String numeroCompte;
    private String prenom;
    private String nom;
    private String email;
    private double solde;
    private AccountType type;

}
