package com.example.bank_sys.entity;

import com.example.bank_sys.enums.AccountType;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Compte {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Date createdAt;
    private String numeroCompte;
    private String prenom;
    private String nom;
    private String email;
    private double solde;
    @Enumerated(EnumType.STRING)
    private AccountType type;


}
