package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class RandomSearchTest {

    @Mock
    private StoppingCondition mockStoppingCondition;
    @Mock
    private ChromosomeGenerator<BinaryChromosome> mockChromosomeGenerator;
    @Mock
    private FitnessFunction<BinaryChromosome> mockSizeFF;
    @Mock
    private FitnessFunction<BinaryChromosome> mockCoverageFF;

    private RandomSearch<BinaryChromosome> randomSearch;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        randomSearch = new RandomSearch<>(mockStoppingCondition, mockChromosomeGenerator, mockSizeFF, mockCoverageFF);
    }

    @Test
    public void testFindSolution() {
        BinaryChromosome mockChromosome = mock(BinaryChromosome.class);

        when(mockStoppingCondition.searchMustStop()).thenReturn(false, true);
        when(mockChromosomeGenerator.get()).thenReturn(mockChromosome);
        when(mockSizeFF.applyAsDouble(mockChromosome)).thenReturn(1.0);
        when(mockCoverageFF.applyAsDouble(mockChromosome)).thenReturn(1.0);

        List<BinaryChromosome> solution = randomSearch.findSolution();

        assertNotNull(solution);
        assertEquals(1, solution.size());
        verify(mockChromosomeGenerator, times(1)).get();
        verify(mockChromosome, times(1)).setFitness1(1.0);
        verify(mockChromosome, times(1)).setFitness2(1.0);
    }

    @Test
    void testFindSolution_MultipleIterations() {
        BinaryChromosome candidate1 = mock(BinaryChromosome.class);
        BinaryChromosome candidate2 = mock(BinaryChromosome.class);
        BinaryChromosome candidate3 = mock(BinaryChromosome.class);

        when(mockChromosomeGenerator.get())
                .thenReturn(candidate1)
                .thenReturn(candidate2)
                .thenReturn(candidate3);

        when(mockStoppingCondition.searchMustStop())
                .thenReturn(false)
                .thenReturn(false)
                .thenReturn(false)
                .thenReturn(true);

        when(mockCoverageFF.applyAsDouble(candidate1)).thenReturn(1.0);
        when(mockSizeFF.applyAsDouble(candidate1)).thenReturn(2.0);
        when(mockCoverageFF.applyAsDouble(candidate2)).thenReturn(1.5);
        when(mockSizeFF.applyAsDouble(candidate2)).thenReturn(1.5);
        when(mockCoverageFF.applyAsDouble(candidate3)).thenReturn(2.0);
        when(mockSizeFF.applyAsDouble(candidate3)).thenReturn(1.0);


        List<BinaryChromosome> result = randomSearch.findSolution();

        verify(mockStoppingCondition).notifySearchStarted();
        verify(mockStoppingCondition, times(3)).notifyFitnessEvaluation();
        verify(mockStoppingCondition, times(4)).searchMustStop();
        verify(mockChromosomeGenerator, times(3)).get();
        verify(mockCoverageFF, times(3)).applyAsDouble(any());
        verify(mockSizeFF, times(3)).applyAsDouble(any());
        assertEquals(3, result.size());
        assertEquals(candidate1, result.getFirst());
    }

    @Test
    void testGetNonDominated() {
        BinaryChromosome c1 = mock(BinaryChromosome.class);
        BinaryChromosome c2 = mock(BinaryChromosome.class);
        BinaryChromosome c3 = mock(BinaryChromosome.class);

        when(c1.getFitness1()).thenReturn(50.0);
        when(c1.getFitness2()).thenReturn(7.0);

        when(c2.getFitness1()).thenReturn(90.0);
        when(c2.getFitness2()).thenReturn(3.0);

        when(c3.getFitness1()).thenReturn(100.0);
        when(c3.getFitness2()).thenReturn(2.0);

        List<BinaryChromosome> population = List.of(c1, c2, c3);

        List<BinaryChromosome> nondominated = randomSearch.getNonDominated(population);

        assertEquals(1, nondominated.size());
        assertEquals(c3, nondominated.get(0));
    }

    @Test
    void testDominates() {
        BinaryChromosome c1 = mock(BinaryChromosome.class);
        BinaryChromosome c2 = mock(BinaryChromosome.class);
        when(c1.getFitness1()).thenReturn(1.0);
        when(c1.getFitness2()).thenReturn(2.0);
        when(c2.getFitness1()).thenReturn(1.5);
        when(c2.getFitness2()).thenReturn(1.5);


        assertTrue(randomSearch.dominates(c2, c1));
        assertFalse(randomSearch.dominates(c1, c2));
    }



}
