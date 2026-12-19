package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetServiceImplTest {

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    ProjetServiceImpl projetService;

    @Test
    void addProjet_doitSauvegarderLeProjet() {
        Projet projet = new Projet();
        projet.setSujet("Pipeline CI/CD");
        when(projetRepository.save(projet)).thenReturn(projet);

        assertEquals("Pipeline CI/CD", projetService.addProjet(projet).getSujet());
    }

    @Test
    void getProjetById_existant_doitRetournerLeProjet() {
        Projet projet = new Projet();
        projet.setId(1L);
        when(projetRepository.findById(1L)).thenReturn(Optional.of(projet));

        assertEquals(1L, projetService.getProjetById(1L).getId());
    }

    @Test
    void getAllProjets_doitRetournerLaListe() {
        when(projetRepository.findAll()).thenReturn(List.of(new Projet()));

        assertEquals(1, projetService.getAllProjets().size());
    }

    @Test
    void deleteProjet_doitAppelerDeleteById() {
        projetService.deleteProjet(1L);

        verify(projetRepository).deleteById(1L);
    }
}
