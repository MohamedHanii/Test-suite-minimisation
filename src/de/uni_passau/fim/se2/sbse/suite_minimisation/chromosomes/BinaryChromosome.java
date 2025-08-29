package de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes;

import de.uni_passau.fim.se2.sbse.suite_minimisation.crossover.Crossover;
import de.uni_passau.fim.se2.sbse.suite_minimisation.mutation.Mutation;

public class BinaryChromosome extends Chromosome<BinaryChromosome> {

    private final boolean[] genes;
    private final Mutation<BinaryChromosome> mutation;
    private final Crossover<BinaryChromosome> crossover;
    private double fitness1;
    private double fitness2;
    private double distance;
    private double rank;

    public BinaryChromosome(boolean[] genes, Mutation<BinaryChromosome> mutation, Crossover<BinaryChromosome> crossover) {
        super(mutation, crossover);
        this.genes = genes;
        this.mutation = mutation;
        this.crossover = crossover;
    }


    @Override
    public BinaryChromosome copy() {
        return new BinaryChromosome(genes, mutation, crossover);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof BinaryChromosome other)) return false;
        return java.util.Arrays.equals(this.genes, other.genes);
    }

    @Override
    public int hashCode() {
        return java.util.Arrays.hashCode(genes);
    }

    @Override
    public BinaryChromosome self() {
        return this;
    }

    public boolean[] getGenes() {
        return genes;
    }

    public int getSize() {
        return genes.length;
    }

    public double getFitness1() {
        return fitness1;
    }

    public void setFitness1(double fitness1) {
        this.fitness1 = fitness1;
    }

    public double getFitness2() {
        return fitness2;
    }

    public void setFitness2(double fitness2) {
        this.fitness2 = fitness2;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    public double getRank() {
        return rank;
    }

    public void setRank(double rank) {
        this.rank = rank;
    }
}
