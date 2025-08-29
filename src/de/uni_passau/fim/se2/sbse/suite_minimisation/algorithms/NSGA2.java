package de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms;

import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.BinaryChromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.Chromosome;
import de.uni_passau.fim.se2.sbse.suite_minimisation.chromosomes.ChromosomeGenerator;
import de.uni_passau.fim.se2.sbse.suite_minimisation.fitness_functions.FitnessFunction;
import de.uni_passau.fim.se2.sbse.suite_minimisation.selection.Selection;
import de.uni_passau.fim.se2.sbse.suite_minimisation.stopping_conditions.StoppingCondition;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.Pair;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;

@SuppressWarnings("unchecked")
public class NSGA2<C extends Chromosome<C>> implements GeneticAlgorithm<C> {

    private final StoppingCondition stoppingCondition;
    private final ChromosomeGenerator<C> chromosomeGenerator;
    private final FitnessFunction<C> sizeFF;
    private final FitnessFunction<C> coverageFF;
    private final Selection<C> selection;
    private final Random random;

    private final int populationSize = 250;

    public int getPopulationSize() {
        return populationSize;
    }

    public NSGA2(StoppingCondition stoppingCondition, ChromosomeGenerator<C> chromosomeGenerator, FitnessFunction<C> sizeFF, FitnessFunction<C> coverageFF, Selection<C> selection, Random random) {
        this.stoppingCondition = stoppingCondition;
        this.chromosomeGenerator = chromosomeGenerator;
        this.sizeFF = sizeFF;
        this.coverageFF = coverageFF;
        this.selection = selection;
        this.random = random;
    }

    @Override
    public List<C> findSolution() {
        notifySearchStarted();

        List<C> population = getInitialPopulation();
        List<C> offspringPopulation = generateOffspring(population);

        while (!searchMustStop()) {
            List<C> combined = new ArrayList<>(population);
            combined.addAll(offspringPopulation);

            List<List<Integer>> fronts = fastNonDominatedSort(combined);
            population.clear();

            for (List<Integer> frontIndices : fronts) {
                List<C> front = new ArrayList<>();
                for (int index : frontIndices) {
                    front.add(combined.get(index));
                }

                calculateCrowdingDistanceAndSort((List<BinaryChromosome>)front);

                for (C individual : front) {
                    population.add(individual);
                    if (population.size() == populationSize) {
                        break;
                    }
                }

                if (population.size() == populationSize) {
                    break;
                }

            }
            offspringPopulation = generateOffspring(population);
        }

        List<List<Integer>> nonDominatedSortedSolution = fastNonDominatedSort(population);
        List<C> result = new ArrayList<>();
        for (int index : nonDominatedSortedSolution.getFirst()) {
            result.add(population.get(index));
        }

        return result;
    }

    @Override
    public StoppingCondition getStoppingCondition() {
        return stoppingCondition;
    }


    public List<List<Integer>> fastNonDominatedSort(List<C> solutions) {
        List<List<Integer>> front = new ArrayList<>();
        front.add(new ArrayList<>());

        List<List<Integer>> S = new ArrayList<>();
        int[] n = new int[solutions.size()];

        for (int i = 0; i < solutions.size(); i++) {
            S.add(new ArrayList<>());
            n[i] = 0;
        }

        for (int p = 0; p < solutions.size(); p++) {
            for (int q = 0; q < solutions.size(); q++) {
                if (dominates(solutions.get(p), solutions.get(q))) {
                    S.get(p).add(q);
                } else if (dominates(solutions.get(q), solutions.get(p))) {
                    n[p]++;
                }
            }

            if (n[p] == 0) {
                front.getFirst().add(p);
                ((BinaryChromosome) solutions.get(p)).setRank(0);
            }
        }

        int i = 0;
        while (!front.get(i).isEmpty()) {
            List<Integer> Q = new ArrayList<>();
            for (int p : front.get(i)) {
                for (int q : S.get(p)) {
                    n[q]--;
                    if (n[q] == 0) {
                        Q.add(q);
                        ((BinaryChromosome) solutions.get(q)).setRank(i + 1);
                    }
                }
            }
            i++;
            front.add(Q);
        }

        front.removeLast();
        return front;
    }


    public List<C> getInitialPopulation() {
        List<C> population = new ArrayList<>();

        for (int i = 0; i < populationSize; i++) {
            C candidate = chromosomeGenerator.get();
            ((BinaryChromosome)candidate).setFitness1(coverageFF.applyAsDouble(candidate));
            ((BinaryChromosome)candidate).setFitness2(sizeFF.applyAsDouble(candidate));
            population.add(candidate);
        }
        notifyFitnessEvaluation(populationSize);

        List<List<Integer>> fronts = fastNonDominatedSort(population);
        for (List<Integer> frontIndices : fronts) {
            List<C> front = new ArrayList<>();
            for (int index : frontIndices) {
                front.add(population.get(index));
            }
            calculateCrowdingDistanceAndSort((List<BinaryChromosome>)front);
        }

        return population;
    }

    public List<C> generateOffspring(List<C> population) {
        List<C> offspringPopulation = new ArrayList<>();
        while (offspringPopulation.size() < population.size()) {
            C parent1 = selection.apply(population);
            C parent2 = selection.apply(population);

            Pair<C> offspring;

            double pXOVER = 0.9;
            if (random.nextDouble() < pXOVER) {
                offspring = parent1.crossover(parent2);
            } else {
                offspring = Pair.of(parent1, parent2);
            }

            C offspring1 = offspring.getFst().mutate();
            C offspring2 = offspring.getSnd().mutate();

            ((BinaryChromosome) offspring1).setFitness1(coverageFF.applyAsDouble(offspring1));
            ((BinaryChromosome) offspring1).setFitness2(sizeFF.applyAsDouble(offspring1));

            ((BinaryChromosome) offspring2).setFitness1(coverageFF.applyAsDouble(offspring2));
            ((BinaryChromosome) offspring2).setFitness2(sizeFF.applyAsDouble(offspring2));

            offspringPopulation.add(offspring1);
            offspringPopulation.add(offspring2);
        }

        notifyFitnessEvaluation(offspringPopulation.size());
        return offspringPopulation;
    }

    public boolean dominates(C solution1, C solution2) {
        return ((BinaryChromosome)solution1).getFitness1() >= ((BinaryChromosome)solution2).getFitness1() && ((BinaryChromosome)solution1).getFitness2() <= ((BinaryChromosome)solution2).getFitness2()
                && (((BinaryChromosome)solution1).getFitness1() > ((BinaryChromosome)solution2).getFitness1() || ((BinaryChromosome)solution1).getFitness2() < ((BinaryChromosome)solution2).getFitness2());
    }

    public void calculateCrowdingDistanceAndSort(List<BinaryChromosome> front) {
        int n = front.size();
        if (n == 0) return;

        List<SolutionData> data = new ArrayList<>();
        for (int i = 0; i < front.size(); i++) {
            data.add(new SolutionData(i, (front.get(i)).getFitness1(), (front.get(i)).getFitness2()));
        }

        List<SolutionData> sorted1 = new ArrayList<>(data);
        sorted1.sort(Comparator.comparingDouble(SolutionData::fitness1));

        List<SolutionData> sorted2 = new ArrayList<>(data);
        sorted2.sort(Comparator.comparingDouble(SolutionData::fitness2));


        double[] distance = new double[front.size()];


        double rangeFitness1 = getMaxFitness1(front) - getMinFitness1(front);
        double rangeFitness2 = getMaxFitness2(front) - getMinFitness2(front);

        distance[sorted1.getFirst().index()] = Double.MAX_VALUE;
        distance[sorted1.getLast().index()] = Double.MAX_VALUE;

        distance[sorted2.getFirst().index()] = Double.MAX_VALUE;
        distance[sorted2.getLast().index()] = Double.MAX_VALUE;

        for (int k = 1; k < front.size() - 1; k++) {
            int index = sorted1.get(k).index();
            distance[index] += (sorted1.get(k + 1).fitness1() - sorted1.get(k - 1).fitness1()) / rangeFitness1;
        }


        for (int k = 1; k < front.size() - 1; k++) {
            int index = sorted2.get(k).index();
            distance[index] += (sorted2.get(k + 1).fitness2() - sorted2.get(k - 1).fitness2()) / rangeFitness2;
        }

        for (int k = 0; k < front.size(); k++) {
            (front.get(k)).setDistance(distance[k]);
        }

        front.sort((s1, s2) -> Double.compare((s2).getDistance(), (s1).getDistance()));
    }

    private double getMaxFitness1(List<BinaryChromosome> front) {
        return front.stream().mapToDouble(BinaryChromosome::getFitness1).max().orElse(0);
    }

    private double getMinFitness1(List<BinaryChromosome> front) {
        return front.stream().mapToDouble(BinaryChromosome::getFitness1).min().orElse(0);
    }

    private double getMaxFitness2(List<BinaryChromosome> front) {
        return front.stream().mapToDouble(BinaryChromosome::getFitness2).max().orElse(0);
    }

    private double getMinFitness2(List<BinaryChromosome> front) {
        return front.stream().mapToDouble(BinaryChromosome::getFitness2).min().orElse(0);
    }

    record SolutionData(int index, double fitness1, double fitness2) {
    }

}
