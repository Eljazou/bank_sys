package com.example.bank_sys;

import com.example.bank_sys.entity.Compte;
import com.example.bank_sys.enums.AccountType;
import com.example.bank_sys.repository.CompteRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.Date;
import java.util.UUID;

@SpringBootApplication
public class BankSysApplication {

    public static void main(String[] args) {
        SpringApplication.run(BankSysApplication.class, args);
    }
    @Bean
    CommandLineRunner start(CompteRepository compteRepository){
        return args -> {
                Compte compte = Compte.builder()
                        .numeroCompte(UUID.randomUUID().toString())
                        .nom("El jazouly")
                        .solde(10000.00)
                        .email("eljazouly@gmail.com")
                        .prenom("Abdessamad")
                        .type(AccountType.CURRENT_ACCOUNT)
                        .createdAt(new Date())
                        .build();
                compteRepository.save(compte);
        };
    }

}
