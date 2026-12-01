package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.ProjetDetaille;
import tn.esprit.backend.service.IProjetDetailleService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetDetailleControllerTest {

    @Mock
    private IProjetDetailleService projetDetailleService;

    @InjectMocks
    private ProjetDetailleController projetDetailleController;

    @Test
    void testCrudProjetDetaille() {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(1L);
        when(projetDetailleService.addProjetDetaille(d)).thenReturn(d);
        when(projetDetailleService.updateProjetDetaille(d)).thenReturn(d);
        when(projetDetailleService.getProjetDetailleById(1L)).thenReturn(d);
        when(projetDetailleService.getAllProjetsDetailles()).thenReturn(List.of(d));

        assertEquals(d, projetDetailleController.addProjetDetaille(d));
        assertEquals(d, projetDetailleController.updateProjetDetaille(d));
        assertEquals(d, projetDetailleController.getProjetDetailleById(1L));
        assertEquals(1, projetDetailleController.getAllProjetsDetailles().size());
        projetDetailleController.deleteProjetDetaille(1L);
        verify(projetDetailleService).deleteProjetDetaille(1L);
    }

    @Test
    void testRelationsProjetDetaille() {
        ProjetDetaille d = new ProjetDetaille();
        d.setId(1L);
        when(projetDetailleService.getProjetDetaillesByProjet(3L)).thenReturn(List.of(d));
        when(projetDetailleService.assignProjetDetailleToProjet(1L, 3L)).thenReturn(d);

        assertEquals(1, projetDetailleController.getProjetDetaillesByProjet(3L).size());
        assertEquals(d, projetDetailleController.assignProjetDetailleToProjet(1L, 3L));
    }
}
