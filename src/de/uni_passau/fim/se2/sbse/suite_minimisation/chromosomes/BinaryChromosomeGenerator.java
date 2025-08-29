package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;

import java.util.Random;

public class BinaryChromosomeGenerator implements ChromosomeGenerator<BinaryChromosome> {

    private final Random random;
    private final Mutation<BinaryChromosome> mutation;
    private final Crossover<BinaryChromosome> crossover;
    private final int numberTestCases;

    public BinaryChromosomeGenerator(final Random random, final Mutation<BinaryChromosome> mutation, Crossover<BinaryChromosome> crossover, int numberTestCases) {
        this.random = random;
        this.mutation = mutation;
        this.crossover = crossover;
        this.numberTestCases = numberTestCases;
    }

    // using chatgpt
    @Override
    public BinaryChromosome get() {
        boolean[] array = new boolean[numberTestCases];
        int numberOfTrueValues = random.nextInt(numberTestCases) + 1;

        for (int i = 0; i < numberOfTrueValues; i++) {
            int randomIndex = random.nextInt(numberTestCases);
            array[randomIndex] = true;
        }

        return new BinaryChromosome(array, mutation, crossover);
    }
}
