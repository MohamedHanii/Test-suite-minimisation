package de.uni_passau.fim.se2.sbse.suite_minimisation.mutation;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class BitFlipMutationTest {

    @Mock
    private Random mockRandom;
    @Mock
    private Crossover<BinaryChromosome> mockCrossover;

    private BitFlipMutation bitFlipMutation;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        bitFlipMutation = new BitFlipMutation(mockRandom);
    }

    @Test
    public void testApply_SingleMutation() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        boolean[] genes = {true, false, true, false, true};
        boolean[] expectedGenes = {false, false, true, false, true};

        when(mockChromosome.getGenes()).thenReturn(genes.clone());
        when(mockChromosome.getSize()).thenReturn(genes.length);

        when(mockChromosome.copy()).thenReturn(new BinaryChromosome(genes.clone(), bitFlipMutation, mockCrossover));

        when(mockRandom.nextDouble()).thenReturn(0.05);
        when(mockRandom.nextInt(genes.length)).thenReturn(1);

        BinaryChromosome mutatedChromosome = bitFlipMutation.apply(mockChromosome);

        assertArrayEquals(expectedGenes, mutatedChromosome.getGenes());
    }

    @Test
    public void testApply_NoMutation() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        boolean[] genes = {true, false, true, false, true};  // Example chromosome
        boolean[] expectedGenes = {true, false, true, false, true};  // No mutation should occur

        // Mock the chromosome behavior
        when(mockChromosome.getGenes()).thenReturn(genes.clone());
        when(mockChromosome.getSize()).thenReturn(genes.length);
        when(mockChromosome.copy()).thenReturn(new BinaryChromosome(genes.clone(), bitFlipMutation, mockCrossover));

        // Ensure no mutation will happen
        when(mockRandom.nextDouble()).thenReturn(0.99);  // No mutation, high probability value

        BinaryChromosome mutatedChromosome = bitFlipMutation.apply(mockChromosome);

        // The genes should stay the same as no mutation occurs
        assertArrayEquals(expectedGenes, mutatedChromosome.getGenes());
    }

    @Test
    public void testApply_ForceFlip() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        boolean[] genes = {false, false, false, false};  // All genes are false initially
        boolean[] expectedGenes = {false, false, false, true};  // Ensure at least one true value, here the last bit

        // Mock the chromosome behavior
        when(mockChromosome.getGenes()).thenReturn(genes.clone());
        when(mockChromosome.getSize()).thenReturn(genes.length);
        when(mockChromosome.copy()).thenReturn(new BinaryChromosome(genes.clone(), bitFlipMutation, mockCrossover));

        // Ensure no mutation would normally happen, but force a true value
        when(mockRandom.nextDouble()).thenReturn(0.99);  // No mutation normally
        when(mockRandom.nextInt(genes.length)).thenReturn(3);  // Force the mutation at index 3

        BinaryChromosome mutatedChromosome = bitFlipMutation.apply(mockChromosome);

        // The last gene should be forced to true
        assertArrayEquals(expectedGenes, mutatedChromosome.getGenes());
    }

    @Test
    public void testApply_ForceMutation() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        boolean[] genes = {false, false, false, false};
        boolean[] expectedGenes = {true, false, false, false};

        when(mockChromosome.getGenes()).thenReturn(genes.clone());
        when(mockChromosome.getSize()).thenReturn(genes.length);

        when(mockChromosome.copy()).thenReturn(new BinaryChromosome(genes.clone(), bitFlipMutation, mockCrossover));

        when(mockRandom.nextDouble()).thenReturn(0.0);
        when(mockRandom.nextInt(genes.length)).thenReturn(0);

        BinaryChromosome mutatedChromosome = bitFlipMutation.apply(mockChromosome);

        assertArrayEquals(expectedGenes, mutatedChromosome.getGenes());
    }

    @Test
    public void testApply_NoMutationWithMaxThreshold() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        boolean[] genes = {true, true, true, true};
        boolean[] expectedGenes = {true, true, true, true};

        when(mockChromosome.getGenes()).thenReturn(genes.clone());
        when(mockChromosome.getSize()).thenReturn(genes.length);

        when(mockChromosome.copy()).thenReturn(new BinaryChromosome(genes.clone(), bitFlipMutation, mockCrossover));

        when(mockRandom.nextDouble()).thenReturn(1.0);
        BinaryChromosome mutatedChromosome = bitFlipMutation.apply(mockChromosome);

        assertArrayEquals(expectedGenes, mutatedChromosome.getGenes());
    }
}
