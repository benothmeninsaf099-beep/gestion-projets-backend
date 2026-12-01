package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.service.IProjetService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ProjetControllerTest {

    @Mock
    private IProjetService projetService;

    @InjectMocks
    private ProjetController projetController;

    @Test
    void testCrudProjet() {
        Projet p = new Projet();
        p.setId(1L);
        when(projetService.addProjet(p)).thenReturn(p);
        when(projetService.updateProjet(p)).thenReturn(p);
        when(projetService.getProjetById(1L)).thenReturn(p);
        when(projetService.getAllProjets()).thenReturn(List.of(p));

        assertEquals(p, projetController.addProjet(p));
        assertEquals(p, projetController.updateProjet(p));
        assertEquals(p, projetController.getProjetById(1L));
        assertEquals(1, projetController.getAllProjets().size());
        projetController.deleteProjet(1L);
        verify(projetService).deleteProjet(1L);
    }
}
