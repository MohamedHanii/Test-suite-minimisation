package de.uni_passau.fim.se2.sbse.suite_minimisation.mutation;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;

import java.util.Random;

public class BitFlipMutation implements Mutation<BinaryChromosome> {

    private final Random random;

    public BitFlipMutation(final Random random) {
        this.random = random;
    }

    @Override
    public BinaryChromosome apply(BinaryChromosome binaryChromosome) {
        double pMutate = 1.0 / binaryChromosome.getSize();
        BinaryChromosome mutated = binaryChromosome.copy();

        for (int j = 0; j < mutated.getGenes().length;j++) {
            if (random.nextDouble() < pMutate) {
                mutated.getGenes()[j] = !mutated.getGenes()[j];
                break;
            }
        }

        boolean hasTrue = false;
        for (boolean value : mutated.getGenes()) {
            if (value) {
                hasTrue = true;
                break;
            }
        }

        if (!hasTrue) {
            int randomIndex = random.nextInt(mutated.getSize());
            mutated.getGenes()[randomIndex] = true;
        }

        return mutated;
    }

}