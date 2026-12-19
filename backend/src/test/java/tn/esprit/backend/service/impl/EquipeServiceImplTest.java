package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.repository.EntrepriseRepository;
import tn.esprit.backend.repository.EquipeRepository;
import tn.esprit.backend.repository.ProjetRepository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    EquipeRepository equipeRepository;

    @Mock
    EntrepriseRepository entrepriseRepository;

    @Mock
    ProjetRepository projetRepository;

    @InjectMocks
    EquipeServiceImpl equipeService;

    @Test
    void addEquipe_doitSauvegarderLEquipe() {
        Equipe equipe = new Equipe();
        equipe.setNom("Equipe DevOps");
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.addEquipe(equipe);

        assertEquals("Equipe DevOps", resultat.getNom());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void getEquipeById_inexistante_doitRetournerNull() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void getEquipesByEntreprise_doitRetournerLesEquipesDeLEntreprise() {
        when(equipeRepository.findByEntrepriseId(1L)).thenReturn(List.of(new Equipe()));

        assertEquals(1, equipeService.getEquipesByEntreprise(1L).size());
    }

    @Test
    void deleteEquipe_doitAppelerDeleteById() {
        equipeService.deleteEquipe(5L);

        verify(equipeRepository).deleteById(5L);
    }

    @Test
    void assignEquipeToEntreprise_doitAffecterLEntreprise() {
        Equipe equipe = new Equipe();
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Esprit");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(2L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToEntreprise(1L, 2L);

        assertEquals("Esprit", resultat.getEntreprise().getNom());
    }

    @Test
    void assignEquipeToProjet_doitAjouterLeProjet() {
        Equipe equipe = new Equipe();
        equipe.setProjets(new ArrayList<>());
        Projet projet = new Projet();
        projet.setSujet("Application DevOps");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe resultat = equipeService.assignEquipeToProjet(1L, 3L);

        assertEquals(1, resultat.getProjets().size());
        assertEquals("Application DevOps", resultat.getProjets().get(0).getSujet());
    }
}
