package com.example.bank_sys.graphql;

import com.example.bank_sys.dto.CompteDTO;
import com.example.bank_sys.service.CompteService;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import java.util.List;

/**
 * Contrôleur GraphQL : il joue le même rôle que CompteRestController,
 * mais pour GraphQL. Il appelle uniquement CompteService (jamais le repository).
 */
@Controller // @Controller (et non @RestController) : c'est la règle de Spring GraphQL
public class CompteGraphQLController {

    // Le service contient la logique métier ; on le réutilise tel quel
    private final CompteService compteService;

    // Injection par constructeur : Spring fournit le service automatiquement
    public CompteGraphQLController(CompteService compteService) {
        this.compteService = compteService;
    }

    /**
     * Query "comptes" du schéma : renvoie tous les comptes.
     * Le nom de la méthode doit être identique au nom de la query.
     */
    @QueryMapping
    public List<CompteDTO> comptes() {
        return compteService.getAllComptes();
    }

    /**
     * Query "compteById(id)" du schéma : renvoie un compte par son id.
     * Le type ID de GraphQL est converti en Long pour appeler le service.
     */
    @QueryMapping
    public CompteDTO compteById(@Argument Long id) {
        return compteService.getCompte(id);
    }

    /**
     * Mutation "createCompte(compte)" du schéma : crée un compte.
     * L'argument "compte" (CompteInput) est converti automatiquement en CompteDTO
     * car les noms des champs sont identiques ; le service fait ensuite le travail
     * (règle du solde, numéro de compte généré, sauvegarde).
     */
    @MutationMapping
    public CompteDTO createCompte(@Argument CompteDTO compte) {
        return compteService.createCompte(compte);
    }
}
