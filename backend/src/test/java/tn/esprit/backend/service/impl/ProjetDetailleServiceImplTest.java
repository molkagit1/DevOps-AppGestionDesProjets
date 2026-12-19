package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.repository.ProjetDetailleRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleServiceImplTest {

    @Mock
    ProjetDetailleRepository projetDetailleRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetDetailleServiceImpl projetDetailleService;

    @Test
    void addProjetDetaille_doitSauvegarder() {
        ProjetDetaille pd = new ProjetDetaille();
        pd.setTechnologie("Spring Boot");
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        assertEquals("Spring Boot", projetDetailleService.addProjetDetaille(pd).getTechnologie());
    }

    @Test
    void getProjetDetaillesByProjet_doitRetournerLaListe() {
        when(projetDetailleRepository.findByProjetId(1L)).thenReturn(List.of(new ProjetDetaille()));

        assertEquals(1, projetDetailleService.getProjetDetaillesByProjet(1L).size());
    }

    @Test
    void assignProjetDetailleToProjet_doitAffecterLeProjet() {
        ProjetDetaille pd = new ProjetDetaille();
        Projet projet = new Projet();
        projet.setSujet("Gestion de projets");
        when(projetDetailleRepository.findById(1L)).thenReturn(Optional.of(pd));
        when(projetRepository.findById(2L)).thenReturn(Optional.of(projet));
        when(projetDetailleRepository.save(pd)).thenReturn(pd);

        ProjetDetaille resultat = projetDetailleService.assignProjetDetailleToProjet(1L, 2L);

        assertEquals("Gestion de projets", resultat.getProjet().getSujet());
    }
}
