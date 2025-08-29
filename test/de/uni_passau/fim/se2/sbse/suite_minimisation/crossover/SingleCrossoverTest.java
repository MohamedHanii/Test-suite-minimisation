package de.uni_passau.fim.se2.sbse.suite_minimisation.crossover;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.*;

public class SingleCrossoverTest {
    @Mock
    private Random mockRandom;

    @Mock
    private Mutation<BinaryChromosome> mockMutation;

    private SingleCrossover crossover;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        crossover = new SingleCrossover(mockRandom);
    }

    @Test
    public void testApply() {
        BinaryChromosome parent1 = mock(BinaryChromosome.class);
        BinaryChromosome parent2 = mock(BinaryChromosome.class);

        boolean[] genes1 = {true, true, false, false};
        boolean[] genes2 = {false, false, true, true};

        when(parent1.getGenes()).thenReturn(genes1);
        when(parent2.getGenes()).thenReturn(genes2);
        when(parent1.getSize()).thenReturn(genes1.length);
        when(parent2.getSize()).thenReturn(genes2.length);
        when(parent1.getMutation()).thenReturn(mockMutation);
        when(parent2.getMutation()).thenReturn(mockMutation);
        when(parent1.getCrossover()).thenReturn(crossover);
        when(parent2.getCrossover()).thenReturn(crossover);


        int crossoverPoint = 2;
        when(mockRandom.nextInt(genes1.length)).thenReturn(crossoverPoint);

        Pair<BinaryChromosome> offspringPair = crossover.apply(parent1, parent2);

        BinaryChromosome offspring1 = offspringPair.getFst();
        BinaryChromosome offspring2 = offspringPair.getSnd();

        boolean[] expectedOffspring1Genes = {true, true, true, true};
        boolean[] expectedOffspring2Genes = {false, false, false, false};

        assertArrayEquals(expectedOffspring1Genes, offspring1.getGenes());
        assertArrayEquals(expectedOffspring2Genes, offspring2.getGenes());

        verify(parent1).getGenes();
        verify(parent2).getGenes();
        verify(mockRandom).nextInt(genes1.length);
    }
}
