package tn.esprit.backend.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.service.IEquipeService;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class EquipeControllerTest {

    @Mock
    private IEquipeService equipeService;

    @InjectMocks
    private EquipeController equipeController;

    @Test
    void testCrudEquipe() {
        Equipe eq = new Equipe();
        eq.setId(1L);
        when(equipeService.addEquipe(eq)).thenReturn(eq);
        when(equipeService.updateEquipe(eq)).thenReturn(eq);
        when(equipeService.getEquipeById(1L)).thenReturn(eq);
        when(equipeService.getAllEquipes()).thenReturn(List.of(eq));

        assertEquals(eq, equipeController.addEquipe(eq));
        assertEquals(eq, equipeController.updateEquipe(eq));
        assertEquals(eq, equipeController.getEquipeById(1L));
        assertEquals(1, equipeController.getAllEquipes().size());
        equipeController.deleteEquipe(1L);
        verify(equipeService).deleteEquipe(1L);
    }

    @Test
    void testRelationsEquipe() {
        Equipe eq = new Equipe();
        eq.setId(1L);
        when(equipeService.getEquipesByEntreprise(5L)).thenReturn(List.of(eq));
        when(equipeService.assignEquipeToEntreprise(1L, 5L)).thenReturn(eq);
        when(equipeService.assignEquipeToProjet(1L, 3L)).thenReturn(eq);

        assertEquals(1, equipeController.getEquipesByEntreprise(5L).size());
        assertEquals(eq, equipeController.assignEquipeToEntreprise(1L, 5L));
        assertEquals(eq, equipeController.assignEquipeToProjet(1L, 3L));
    }
}
