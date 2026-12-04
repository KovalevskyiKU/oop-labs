package com.kovalevskyi.gems.service;

import com.kovalevskyi.gems.model.Gem;
import com.kovalevskyi.gems.model.GemColor;
import com.kovalevskyi.gems.model.PreciousGem;
import com.kovalevskyi.gems.model.SemiPreciousGem;
import com.kovalevskyi.gems.necklace.Necklace;
import com.kovalevskyi.gems.repository.GemRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NecklaceAssemblerTest {

    private final Gem topaz = new SemiPreciousGem("Topaz", 2.5, 200, 90, GemColor.YELLOW);
    private final Gem ruby = new PreciousGem("Ruby", 2.0, 3000, 70, GemColor.RED);
    private final Gem diamond = new PreciousGem("Diamond", 1.2, 5000, 95, GemColor.COLORLESS);
    private final Gem onyx = new SemiPreciousGem("Onyx", 4.0, 50, 5, GemColor.BLACK);

    @Mock
    private GemRepository repository;

    private NecklaceAssembler assembler;

    @BeforeEach
    void setUp() {
        assembler = new NecklaceAssembler(repository);
    }

    @Test
    void takesMostValuableGemsThatFitBudgetKeepingStockOrder() {
        when(repository.findAll()).thenReturn(List.of(topaz, ruby, diamond, onyx));

        Necklace necklace = assembler.assemble("Gift", 12500, 10);

        assertEquals("Gift", necklace.getName());
        assertEquals(List.of(topaz, diamond, onyx), necklace.getGems());
        verify(repository).findAll();
    }

    @Test
    void limitsNumberOfStones() {
        when(repository.findAll()).thenReturn(List.of(topaz, ruby, diamond, onyx));

        Necklace necklace = assembler.assemble("Small", 1_000_000, 2);

        assertEquals(List.of(ruby, diamond), necklace.getGems());
    }

    @Test
    void returnsEmptyNecklaceWhenNothingFits() {
        when(repository.findAll()).thenReturn(List.of(ruby, diamond));

        assertTrue(assembler.assemble("Cheap", 100, 5).getGems().isEmpty());
    }

    @Test
    void rejectsInvalidArguments() {
        assertThrows(IllegalArgumentException.class, () -> assembler.assemble("x", -1, 1));
        assertThrows(IllegalArgumentException.class, () -> assembler.assemble("x", 1, -1));
        assertThrows(NullPointerException.class, () -> new NecklaceAssembler(null));
        verifyNoInteractions(repository);
    }
}
