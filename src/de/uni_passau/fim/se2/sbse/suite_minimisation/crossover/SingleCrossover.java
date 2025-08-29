package de.uni_passau.fim.se2.sbse.suite_minimisation.crossover;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;
import java.util.Random;


public class SingleCrossover implements Crossover<BinaryChromosome> {

    private final Random random;

    public SingleCrossover(Random random) {
        this.random = random;
    }

    @Override
    public Pair<BinaryChromosome> apply(BinaryChromosome parent1, BinaryChromosome parent2) {
        int length = parent1.getSize();
        int crossoverPoint = random.nextInt(length);

        boolean[] p1 = parent1.getGenes();
        boolean[] p2 = parent2.getGenes();

        boolean[] spring1 = new boolean[length];
        boolean[] spring2 = new boolean[length];

        for (int i = 0; i < length; i++) {
            if (i < crossoverPoint) {
                spring1[i] = p1[i];
                spring2[i] = p2[i];
            } else {
                spring1[i] = p2[i];
                spring2[i] = p1[i];
            }
        }

        BinaryChromosome offspring1 = new BinaryChromosome(spring1,parent1.getMutation(),parent1.getCrossover());
        BinaryChromosome offspring2 = new BinaryChromosome(spring2,parent2.getMutation(),parent2.getCrossover());

        return new Pair<>(offspring1, offspring2);
    }


    @Override
    public Pair<BinaryChromosome> apply(Pair<? extends BinaryChromosome> parents) {
        return Crossover.super.apply(parents);
    }
}