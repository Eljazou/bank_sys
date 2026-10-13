package com.example.bank_sys.service;

import com.example.bank_sys.dto.CompteDTO;
import com.example.bank_sys.entity.Compte;
import com.example.bank_sys.mapper.CompteMapper;
import com.example.bank_sys.repository.CompteRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
public class CompteServiceImpl implements CompteService {

    private final CompteRepository compteRepository;
    private final CompteMapper compteMapper;

    public CompteServiceImpl(CompteRepository compteRepository, CompteMapper compteMapper) {
        this.compteRepository = compteRepository;
        this.compteMapper = compteMapper;
    }

    @Override
    public CompteDTO getCompte(Long id) {
        Compte c = compteRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Compte introuvable"));
        return compteMapper.toDTO(c);
    }

    @Override
    public List<CompteDTO> getAllComptes() {
        return compteRepository.findAll().stream()
                .map(compteMapper::toDTO)
                .toList();
    }

    @Override
    public CompteDTO createCompte(CompteDTO dto) {
        if (dto.getSolde() < 0) {   // exemple de règle métier
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Le solde ne peut pas être négatif");
        }
        Compte compte = compteMapper.toEntity(dto);
        compte.setCreatedAt(new Date());
        compte.setNumeroCompte(UUID.randomUUID().toString());
        return compteMapper.toDTO(compteRepository.save(compte));
    }
}