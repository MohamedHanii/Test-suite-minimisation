package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.selection.Selection;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;
import java.util.Random;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

public class NSGA2Test {

    @Mock
    private StoppingCondition mockStoppingCondition;
    @Mock
    private ChromosomeGenerator<BinaryChromosome> mockChromosomeGenerator;
    @Mock
    private FitnessFunction<BinaryChromosome> mockSizeFF;
    @Mock
    private FitnessFunction<BinaryChromosome> mockCoverageFF;
    @Mock
    private Selection<BinaryChromosome> mockSelection;
    @Mock
    private Random mockRandom;

    private NSGA2<BinaryChromosome> nsga2;

    @BeforeEach
    public void setUp() {
        MockitoAnnotations.openMocks(this);
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);
        when(mockChromosomeGenerator.get()).thenReturn(mockChromosome);
        when(mockSelection.apply(any())).thenReturn(mockChromosome);
        when(mockChromosome.mutate()).thenReturn(mockChromosome);
        when(mockSizeFF.applyAsDouble(any())).thenReturn(0.01);
        when(mockCoverageFF.applyAsDouble(any())).thenReturn(0.8);
        when(mockChromosome.crossover(any())).thenReturn(new Pair<>(mockChromosome,mockChromosome));
        nsga2 = new NSGA2<>(mockStoppingCondition, mockChromosomeGenerator, mockSizeFF, mockCoverageFF, mockSelection, mockRandom);
    }


    @Test
    void testInitialPopulation() {
        List<BinaryChromosome> population = nsga2.getInitialPopulation();

        assertEquals(250, population.size());
        for (BinaryChromosome chromosome : population) {
            assertNotNull(chromosome);
            assertTrue(chromosome.getFitness1() >= 0);
            assertTrue(chromosome.getFitness2() >= 0);
        }
    }


    @Test
    void testFastNonDominatedSort() {
        List<BinaryChromosome> population = nsga2.getInitialPopulation();
        List<List<Integer>> fronts = nsga2.fastNonDominatedSort(population);

        assertFalse(fronts.isEmpty());
        assertTrue(fronts.get(0).size() <= population.size());
    }

    @Test
    void testGenerateOffspring() {
        List<BinaryChromosome> population = nsga2.getInitialPopulation();
        List<BinaryChromosome> offspring = nsga2.generateOffspring(population);

        assertEquals(population.size(), offspring.size());
        for (BinaryChromosome chromosome : offspring) {
            assertNotNull(chromosome);
            assertTrue(chromosome.getFitness1() >= 0);
            assertTrue(chromosome.getFitness2() >= 0);
        }
    }

    @Test
    void testDominates() {
        BinaryChromosome c1 = mock(BinaryChromosome.class);
        when(c1.getFitness1()).thenReturn(10.0);
        when(c1.getFitness2()).thenReturn(5.0);

        BinaryChromosome c2 = mock(BinaryChromosome.class);
        when(c2.getFitness1()).thenReturn(8.0);
        when(c2.getFitness2()).thenReturn(6.0);

        assertTrue(nsga2.dominates(c1, c2));

        BinaryChromosome c3 = mock(BinaryChromosome.class);
        when(c3.getFitness1()).thenReturn(10.0);
        when(c3.getFitness2()).thenReturn(5.0);

        BinaryChromosome c4 = mock(BinaryChromosome.class);
        when(c4.getFitness1()).thenReturn(10.0);
        when(c4.getFitness2()).thenReturn(5.0);

        assertFalse(nsga2.dominates(c3, c4));
    }

    @Test
    void testStoppingCondition() {
        StoppingCondition stoppingCondition = nsga2.getStoppingCondition();
        assertNotNull(stoppingCondition);
    }

    @Test
    void testFindSolution() {

        when(mockStoppingCondition.searchMustStop()).thenReturn(false, true);

        List<BinaryChromosome> result = nsga2.findSolution();

        assertEquals(nsga2.getPopulationSize(), result.size());

        verify(mockChromosomeGenerator, times(nsga2.getPopulationSize())).get();
        verify(mockSizeFF, times(3 * nsga2.getPopulationSize())).applyAsDouble(any());
        verify(mockCoverageFF, times(3 * nsga2.getPopulationSize())).applyAsDouble(any());
        verify(mockSelection, times(2 * nsga2.getPopulationSize())).apply(anyList());

    }
}
