package de.uni_passau.fim.se2.sbse.suite_minimisation.utils;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

public class UtilsTest {

    @Mock
    private FitnessFunction<BinaryChromosome> f1;

    @Mock
    private FitnessFunction<BinaryChromosome> f2;


    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
    }

    @Test
    public void testComputeHyperVolume_NormalCase() {
        BinaryChromosome chromosome1 = mock(BinaryChromosome.class);
        BinaryChromosome chromosome2 = mock(BinaryChromosome.class);
        BinaryChromosome chromosome3 = mock(BinaryChromosome.class);
        List<BinaryChromosome> front = Arrays.asList(
                chromosome1,
                chromosome2,
                chromosome3
        );

        when(f1.applyAsDouble(chromosome1)).thenReturn(1.0);
        when(f2.applyAsDouble(chromosome1)).thenReturn(2.0);

        when(f1.applyAsDouble(chromosome2)).thenReturn(3.0);
        when(f2.applyAsDouble(chromosome2)).thenReturn(4.0);

        when(f1.applyAsDouble(chromosome3)).thenReturn(5.0);
        when(f2.applyAsDouble(chromosome3)).thenReturn(6.0);

        double r1 = 6.0;
        double r2 = 7.0;

        double expectedHyperVolume = (Math.abs(r1 - 1)) * (Math.abs(r2 - 2)) +
                (Math.abs(1 - 3)) * (Math.abs(r2 - 4)) +
                (Math.abs(3 - 5)) * (Math.abs(r2 - 6));

        double result = Utils.computeHyperVolume(front, f1, f2, r1, r2);
        Assertions.assertEquals(expectedHyperVolume, result, 1e-6);
    }

    @Test
    public void testComputeHyperVolume_SingleElementFront() {
        BinaryChromosome chromosome1 = mock(BinaryChromosome.class);
        List<BinaryChromosome> front = Collections.singletonList(
                chromosome1
        );

        when(f1.applyAsDouble(chromosome1)).thenReturn(1.0);
        when(f2.applyAsDouble(chromosome1)).thenReturn(2.0);

        double r1 = 6.0;
        double r2 = 7.0;

        double expectedHyperVolume = (Math.abs(r1 - 1)) * (Math.abs(r2 - 2));

        double result = Utils.computeHyperVolume(front, f1, f2, r1, r2);
        Assertions.assertEquals(expectedHyperVolume, result, 1e-6);
    }


    @Test
    public void testComputeHyperVolume_NegativeFitnessValues() {
        BinaryChromosome chromosome1 = mock(BinaryChromosome.class);
        BinaryChromosome chromosome2 = mock(BinaryChromosome.class);
        List<BinaryChromosome> front = Arrays.asList(chromosome1, chromosome2);

        when(f1.applyAsDouble(chromosome1)).thenReturn(-1.0);
        when(f2.applyAsDouble(chromosome1)).thenReturn(-2.0);

        when(f1.applyAsDouble(chromosome2)).thenReturn(-3.0);
        when(f2.applyAsDouble(chromosome2)).thenReturn(-4.0);

        double r1 = -6.0;
        double r2 = -7.0;

        double result = Utils.computeHyperVolume(front, f1, f2, r1, r2);

        Assertions.assertEquals(19.0, result, 1e-6);
    }

    @Test
    public void testComputeHyperVolume_LargeNumbers() {
        BinaryChromosome chromosome1 = mock(BinaryChromosome.class);
        BinaryChromosome chromosome2 = mock(BinaryChromosome.class);
        List<BinaryChromosome> front = Arrays.asList(chromosome1, chromosome2);

        when(f1.applyAsDouble(chromosome1)).thenReturn(1e6);
        when(f2.applyAsDouble(chromosome1)).thenReturn(1e6);

        when(f1.applyAsDouble(chromosome2)).thenReturn(2e6);
        when(f2.applyAsDouble(chromosome2)).thenReturn(2e6);

        double r1 = 3e6;
        double r2 = 3e6;

        double expectedHyperVolume = (Math.abs(r1 - 1e6)) * (Math.abs(r2 - 1e6)) +
                (Math.abs(1e6 - 2e6)) * (Math.abs(r2 - 2e6));

        double result = Utils.computeHyperVolume(front, f1, f2, r1, r2);
        Assertions.assertEquals(expectedHyperVolume, result, 1e-6);
    }

}
