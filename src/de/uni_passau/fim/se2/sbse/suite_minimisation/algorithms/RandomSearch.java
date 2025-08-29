package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;

import java.util.ArrayList;
import java.util.List;

public class RandomSearch<C extends Chromosome<C>> implements GeneticAlgorithm<C> {

    private final StoppingCondition stoppingCondition;
    private final ChromosomeGenerator<C> chromosomeGenerator;
    private final FitnessFunction<C> sizeFF;
    private final FitnessFunction<C> coverageFF;

    public RandomSearch(StoppingCondition stoppingCondition, ChromosomeGenerator<C> chromosomeGenerator, FitnessFunction<C> sizeFF, FitnessFunction<C> coverageFF) {
        this.stoppingCondition = stoppingCondition;
        this.chromosomeGenerator = chromosomeGenerator;
        this.sizeFF = sizeFF;
        this.coverageFF = coverageFF;
    }

    @Override
    public List<C> findSolution() {
        notifySearchStarted();
        List<C> result = new ArrayList<>();

        while (!searchMustStop()) {
            C candidate = chromosomeGenerator.get();
            ((BinaryChromosome)candidate).setFitness1(coverageFF.applyAsDouble(candidate));
            ((BinaryChromosome)candidate).setFitness2(sizeFF.applyAsDouble(candidate));
            notifyFitnessEvaluation();

            List<C> combinedPopulation = new ArrayList<>(result);
            combinedPopulation.add(candidate);
            result = getNonDominated(combinedPopulation);
        }

        return result;
    }

    @Override
    public StoppingCondition getStoppingCondition() {
        return stoppingCondition;
    }

    public List<C> getNonDominated(List<C> population) {
        List<C> nondominated = new ArrayList<>();

        for (C x : population) {
            boolean dominated = false;
            for (C y : population) {
                if (dominates(y, x)) {
                    dominated = true;
                    break;
                }
            }
            if (!dominated) {
                nondominated.add(x);
            }
        }

        return nondominated;
    }

    public boolean dominates(C solution1, C solution2) {
        return ((BinaryChromosome)solution1).getFitness1() >= ((BinaryChromosome)solution2).getFitness1() && ((BinaryChromosome)solution1).getFitness2() <= ((BinaryChromosome)solution2).getFitness2()
                && (((BinaryChromosome)solution1).getFitness1() > ((BinaryChromosome)solution2).getFitness1() || ((BinaryChromosome)solution1).getFitness2() < ((BinaryChromosome)solution2).getFitness2());
    }
}
