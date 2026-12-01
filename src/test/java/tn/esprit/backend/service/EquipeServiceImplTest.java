package tn.esprit.backend.service;

import org.junit.jupiter.api.BeforeEach;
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
import tn.esprit.backend.service.impl.EquipeServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeServiceImplTest {

    @Mock
    private EquipeRepository equipeRepository;
    @Mock
    private EntrepriseRepository entrepriseRepository;
    @Mock
    private ProjetRepository projetRepository;

    @InjectMocks
    private EquipeServiceImpl equipeService;

    private Equipe equipe;

    @BeforeEach
    void setUp() {
        equipe = new Equipe();
        equipe.setId(1L);
        equipe.setNom("DevOps");
        equipe.setSpecialite("CI/CD");
        equipe.setProjets(new ArrayList<>());
    }

    @Test
    void testAddEquipe() {
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        assertEquals("DevOps", equipeService.addEquipe(equipe).getNom());
        verify(equipeRepository).save(equipe);
    }

    @Test
    void testUpdateEquipe() {
        equipe.setSpecialite("Cloud");
        when(equipeRepository.save(equipe)).thenReturn(equipe);
        assertEquals("Cloud", equipeService.updateEquipe(equipe).getSpecialite());
    }

    @Test
    void testDeleteEquipe() {
        equipeService.deleteEquipe(1L);
        verify(equipeRepository).deleteById(1L);
    }

    @Test
    void testGetEquipeById() {
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        assertEquals(1L, equipeService.getEquipeById(1L).getId());
    }

    @Test
    void testGetEquipeByIdNotFound() {
        when(equipeRepository.findById(99L)).thenReturn(Optional.empty());
        assertNull(equipeService.getEquipeById(99L));
    }

    @Test
    void testGetAllEquipes() {
        when(equipeRepository.findAll()).thenReturn(List.of(equipe));
        assertEquals(1, equipeService.getAllEquipes().size());
    }

    @Test
    void testGetEquipesByEntreprise() {
        when(equipeRepository.findByEntrepriseId(5L)).thenReturn(List.of(equipe));
        assertEquals(1, equipeService.getEquipesByEntreprise(5L).size());
        verify(equipeRepository).findByEntrepriseId(5L);
    }

    @Test
    void testAssignEquipeToEntreprise() {
        Entreprise entreprise = new Entreprise();
        entreprise.setId(5L);
        entreprise.setNom("Esprit");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(entrepriseRepository.findById(5L)).thenReturn(Optional.of(entreprise));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToEntreprise(1L, 5L);

        assertEquals("Esprit", result.getEntreprise().getNom());
    }

    @Test
    void testAssignEquipeToProjet() {
        Projet projet = new Projet();
        projet.setId(3L);
        projet.setSujet("Gestion des projets");
        when(equipeRepository.findById(1L)).thenReturn(Optional.of(equipe));
        when(projetRepository.findById(3L)).thenReturn(Optional.of(projet));
        when(equipeRepository.save(equipe)).thenReturn(equipe);

        Equipe result = equipeService.assignEquipeToProjet(1L, 3L);

        assertEquals(1, result.getProjets().size());
        assertEquals("Gestion des projets", result.getProjets().get(0).getSujet());
    }
}
