package com.example.bank_sys.web;

import com.example.bank_sys.dto.CompteDTO;
import com.example.bank_sys.entity.Compte;
import com.example.bank_sys.mapper.CompteMapper;
import com.example.bank_sys.repository.CompteRepository;
import com.example.bank_sys.service.CompteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/comptes")
public class CompteRestController {

    private final CompteService compteService;

    public CompteRestController(CompteService compteService) {
        this.compteService = compteService;
    }

    @GetMapping("/{id}")
    public CompteDTO getCompte(@PathVariable Long id) {
        return compteService.getCompte(id);
    }

    @GetMapping
    public List<CompteDTO> getAllComptes() {
        return compteService.getAllComptes();
    }

    @PostMapping
    public CompteDTO createCompte(@RequestBody CompteDTO dto) {
        return compteService.createCompte(dto);
    }
}
