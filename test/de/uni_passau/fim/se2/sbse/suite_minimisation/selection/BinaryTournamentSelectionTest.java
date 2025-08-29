package de.uni_passau.fim.se2.sbse.suite_minimisation.selection;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BinaryTournamentSelectionTest {
    @Mock
    private Random mockRandom;

    @Mock
    private Comparator<BinaryChromosome> mockComparator;

    private BinaryTournamentSelection<BinaryChromosome> selection;


    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        selection = new BinaryTournamentSelection<>(mockComparator, mockRandom);
    }

    @Test
    public void testApply_ValidPopulation() {
        BinaryChromosome mockChromosome1 = mock(BinaryChromosome.class);
        BinaryChromosome mockChromosome2 = mock(BinaryChromosome.class);
        List<BinaryChromosome> population = Arrays.asList(mockChromosome1, mockChromosome2);

        when(mockRandom.nextInt(population.size())).thenReturn(0, 1);
        when(mockComparator.compare(mockChromosome1, mockChromosome2)).thenReturn(-1);

        BinaryChromosome selectedChromosome = selection.apply(population);

        Assertions.assertEquals(mockChromosome2, selectedChromosome);
    }

    @Test
    public void testApply_PopulationWithSingleElement() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        List<BinaryChromosome> population = Collections.singletonList(mockChromosome);

        BinaryChromosome selectedChromosome = selection.apply(population);

        Assertions.assertEquals(mockChromosome, selectedChromosome);
    }

    @Test
    public void testApply_NullPopulation() {
        assertThrows(NullPointerException.class, () -> selection.apply(null));
    }

    @Test
    public void testApply_EmptyPopulation() {
        List<BinaryChromosome> population = List.of();

        assertThrows(NoSuchElementException.class, () -> selection.apply(population));
    }

    @Test
    public void testApply_SameIndexSelection() {
        BinaryChromosome mockChromosome1 = mock(BinaryChromosome.class);
        BinaryChromosome mockChromosome2 = mock(BinaryChromosome.class);
        List<BinaryChromosome> population = Arrays.asList(mockChromosome1, mockChromosome2);

        when(mockRandom.nextInt(population.size())).thenReturn(0, 0, 1); // Repeated index for first selection
        when(mockComparator.compare(mockChromosome1, mockChromosome2)).thenReturn(1);

        BinaryChromosome selectedChromosome = selection.apply(population);

        Assertions.assertEquals(mockChromosome1, selectedChromosome);
    }
}
