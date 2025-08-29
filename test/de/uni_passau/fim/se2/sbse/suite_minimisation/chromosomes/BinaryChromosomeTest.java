package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

public class BinaryChromosomeTest {

    private BinaryChromosome binaryChromosome;
    private final boolean[] genes = new boolean[]{true,false,false,false};

    @Mock
    private Mutation<BinaryChromosome> mutation;

    @Mock
    private Crossover<BinaryChromosome> crossover;


    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
        binaryChromosome = new BinaryChromosome(genes,mutation,crossover);
    }

    @Test
    void testGetGenes() {
        boolean[] result = binaryChromosome.getGenes();
        assertArrayEquals(genes, result);
    }

    @Test
    void testGetSize() {
        int result = binaryChromosome.getSize();
        assertEquals(genes.length, result);
    }

    @Test
    void testCopy() {
        BinaryChromosome copy = binaryChromosome.copy();
        assertNotNull(copy);
        assertEquals(binaryChromosome, copy);
    }

    @Test
    void testEqualsDifferentObject() {
        BinaryChromosome other = new BinaryChromosome(genes, mutation, crossover);
        assertEquals(binaryChromosome, other);
    }

    @Test
    void testHashCode() {
        BinaryChromosome other = new BinaryChromosome(genes, mutation, crossover);
        assertEquals(binaryChromosome.hashCode(), other.hashCode());
    }
}


