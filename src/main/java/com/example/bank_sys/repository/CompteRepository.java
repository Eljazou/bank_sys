package com.example.bank_sys.repository;

import com.example.bank_sys.entity.Compte;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;

@RepositoryRestResource(path = "comptes")
public interface CompteRepository extends JpaRepository<Compte,Long> {
}
