package de.uni_passau.fim.se2.sbse.suite_minimisation.utils;

import de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms.GeneticAlgorithm;
import de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms.SearchAlgorithmType;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MaximizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.MinimizingFitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;


@SuppressWarnings("unchecked")
public class AlgorithmBuilderTest {

    @Mock
    private Random mockRandom;

    @Mock
    private StoppingCondition mockStoppingCondition;


    private AlgorithmBuilder builder;

    private boolean[][] coverageMatrix;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        coverageMatrix = new boolean[][]{
                {true, false, true},
                {false, true, false},
                {true, true, true}
        };

        builder = new AlgorithmBuilder(mockRandom, mockStoppingCondition, coverageMatrix);
    }

    @Test
    public void testMakeTestSuiteSizeFitnessFunction() {
        MinimizingFitnessFunction<BinaryChromosome> sizeFF = (MinimizingFitnessFunction<BinaryChromosome>) builder.getSizeFF();
        BinaryChromosome chromosome = mock(BinaryChromosome.class);
        when(chromosome.getGenes()).thenReturn(new boolean[]{true, false, true});

        double fitness = sizeFF.applyAsDouble(chromosome);
        assertEquals(2.0 / coverageMatrix.length, fitness, 0.001);
    }

    @Test
    public void testMakeTestSuiteCoverageFitnessFunction() {
        MaximizingFitnessFunction<BinaryChromosome> coverageFF = (MaximizingFitnessFunction<BinaryChromosome>) builder.getCoverageFF();
        BinaryChromosome chromosome = mock(BinaryChromosome.class);
        when(chromosome.getGenes()).thenReturn(new boolean[]{true, false, true});

        double fitness = coverageFF.applyAsDouble(chromosome);
        assertEquals(1.0, fitness, 0.001);
    }

    @Test
    public void testBuildNSGA2() {
        GeneticAlgorithm<? extends Chromosome<?>> algorithm = builder.buildAlgorithm(SearchAlgorithmType.NSGA_II);
        assertNotNull(algorithm);
    }

    @Test
    public void testBuildRandomSearch() {
        GeneticAlgorithm<? extends Chromosome<?>> algorithm = builder.buildAlgorithm(SearchAlgorithmType.RANDOM_SEARCH);
        assertNotNull(algorithm);
    }

}
