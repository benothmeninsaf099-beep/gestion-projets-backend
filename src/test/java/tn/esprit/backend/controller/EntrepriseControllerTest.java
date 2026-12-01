package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.service.IEntrepriseService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EntrepriseControllerTest {

    @Mock
    private IEntrepriseService entrepriseService;

    @InjectMocks
    private EntrepriseController entrepriseController;

    @Test
    void testCrudEntreprise() {
        Entreprise e = new Entreprise();
        e.setId(1L);
        when(entrepriseService.addEntreprise(e)).thenReturn(e);
        when(entrepriseService.updateEntreprise(e)).thenReturn(e);
        when(entrepriseService.getEntrepriseById(1L)).thenReturn(e);
        when(entrepriseService.getAllEntreprises()).thenReturn(List.of(e));

        assertEquals(e, entrepriseController.addEntreprise(e));
        assertEquals(e, entrepriseController.updateEntreprise(e));
        assertEquals(e, entrepriseController.getEntrepriseById(1L));
        assertEquals(1, entrepriseController.getAllEntreprises().size());
        entrepriseController.deleteEntreprise(1L);
        verify(entrepriseService).deleteEntreprise(1L);
    }
}
