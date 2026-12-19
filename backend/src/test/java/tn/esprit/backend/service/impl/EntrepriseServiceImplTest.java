package tn.esprit.backend.service.impl;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.repository.EntrepriseRepository;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseServiceImplTest {

    @Mock
    EntrepriseRepository entrepriseRepository;

    @InjectMocks
    EntrepriseServiceImpl entrepriseService;

    @Test
    void addEntreprise_doitSauvegarderEtRetournerLEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setNom("Esprit");
        entreprise.setAdresse("Ariana");
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise resultat = entrepriseService.addEntreprise(entreprise);

        assertEquals("Esprit", resultat.getNom());
        verify(entrepriseRepository).save(entreprise);
    }

    @Test
    void updateEntreprise_doitSauvegarderLesModifications() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        entreprise.setNom("Nouveau nom");
        when(entrepriseRepository.save(entreprise)).thenReturn(entreprise);

        Entreprise resultat = entrepriseService.updateEntreprise(entreprise);

        assertEquals("Nouveau nom", resultat.getNom());
    }

    @Test
    void deleteEntreprise_doitAppelerDeleteById() {
        entrepriseService.deleteEntreprise(1L);

        verify(entrepriseRepository).deleteById(1L);
    }

    @Test
    void getEntrepriseById_existante_doitRetournerLEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(1L);
        when(entrepriseRepository.findById(1L)).thenReturn(Optional.of(entreprise));

        Entreprise resultat = entrepriseService.getEntrepriseById(1L);

        assertNotNull(resultat);
        assertEquals(1L, resultat.getId());
    }

    @Test
    void getEntrepriseById_inexistante_doitRetournerNull() {
        when(entrepriseRepository.findById(99L)).thenReturn(Optional.empty());

        assertNull(entrepriseService.getEntrepriseById(99L));
    }

    @Test
    void getAllEntreprises_doitRetournerLaListe() {
        when(entrepriseRepository.findAll()).thenReturn(List.of(new Entreprise(), new Entreprise()));

        assertEquals(2, entrepriseService.getAllEntreprises().size());
    }
}
