package com.example.bank_sys.service;

import com.example.bank_sys.dto.CompteDTO;

import java.util.List;

public interface CompteService {

    CompteDTO getCompte(Long id);
    CompteDTO createCompte(CompteDTO dto);
    List<CompteDTO> getAllComptes();
}
