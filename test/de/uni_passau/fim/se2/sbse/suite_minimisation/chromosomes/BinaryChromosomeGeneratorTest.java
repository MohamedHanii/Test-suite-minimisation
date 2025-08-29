package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Random;

import static org.junit.Assert.assertSame;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.when;

public class BinaryChromosomeGeneratorTest {

    private BinaryChromosomeGenerator generator;

    @Mock
    private Random mockRandom;
    @Mock
    private Mutation<BinaryChromosome> mockMutation;
    @Mock
    private Crossover<BinaryChromosome> mockCrossover;

    private int numberOfTestCases = 10;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        generator = new BinaryChromosomeGenerator(mockRandom, mockMutation, mockCrossover, numberOfTestCases);
    }

    @Test
    void arrayLengthEqualsNumberOfTestCases() {
        when(mockRandom.nextInt(numberOfTestCases)).thenReturn(2);

        BinaryChromosome chromosome = generator.get();

        assertEquals(numberOfTestCases, chromosome.getGenes().length);
    }

    @Test
    void numberOfTrueValues() {
        when(mockRandom.nextInt(numberOfTestCases)).thenReturn(2);

        BinaryChromosome chromosome = generator.get();
        boolean[] array = chromosome.getGenes();
        long trueCount = 0;
        for (int i = 0; i < numberOfTestCases; i++) {
            if (array[i]) {
                trueCount++;
            }
        }

        assertTrue(trueCount >= 1);
        assertTrue(trueCount <= numberOfTestCases);
    }

    @Test
    void numberTestCasesOne() {
        numberOfTestCases = 1;
        generator = new BinaryChromosomeGenerator(mockRandom, mockMutation, mockCrossover, numberOfTestCases);

        BinaryChromosome chromosome = generator.get();
        boolean[] array = chromosome.getGenes();

        assertEquals(1, array.length);
        assertTrue(array[0]);
    }

    @Test
    void binaryChromosomeConstruction() {
        BinaryChromosome chromosome = generator.get();

        Assertions.assertSame(mockMutation, chromosome.getMutation());
        Assertions.assertSame(mockCrossover, chromosome.getCrossover());
    }

}
