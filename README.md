# Test Suite Minimisation

A Java-based implementation of search-based software engineering (SBSE) algorithms for test suite minimisation, developed as part of the Search-Based Software Engineering course at the University of Passau.

## Overview

This project implements various search algorithms to solve the test suite minimisation problem. The goal is to find the smallest subset of test cases that maintains the same code coverage as the original test suite. The project supports multiple search algorithms including:

- **NSGA-II**: Non-dominated Sorting Genetic Algorithm II for multi-objective optimization
- **Genetic Algorithm**: Single-objective genetic algorithm
- **Random Search**: Baseline random search algorithm

## Features

- **Multi-objective optimization**: Balance between test suite size and code coverage
- **Flexible algorithm framework**: Easy to extend with new search algorithms
- **Comprehensive testing**: Extensive test coverage with JUnit 5
- **Code coverage tracking**: Built-in coverage analysis and reporting
- **Maven integration**: Standard Maven build system with quality plugins

## Project Structure

```
src/de/uni_passau/fim/se2/sbse/suite_minimisation/
├── algorithms/          # Search algorithm implementations
│   ├── GeneticAlgorithm.java
│   ├── NSGA2.java
│   ├── RandomSearch.java
│   └── SearchAlgorithm.java
├── chromosomes/         # Chromosome representations
│   ├── BinaryChromosome.java
│   ├── BinaryChromosomeGenerator.java
│   └── Chromosome.java
├── crossover/          # Genetic crossover operators
│   ├── Crossover.java
│   └── SingleCrossover.java
├── fitness_functions/  # Fitness function implementations
│   ├── FitnessFunction.java
│   ├── MaximizingFitnessFunction.java
│   └── MinimizingFitnessFunction.java
├── mutation/           # Mutation operators
│   ├── BitFlipMutation.java
│   └── Mutation.java
├── selection/          # Selection strategies
│   ├── BinaryTournamentSelection.java
│   └── Selection.java
├── stopping_conditions/ # Algorithm termination conditions
│   ├── MaxFitnessEvaluations.java
│   └── StoppingCondition.java
├── utils/              # Utility classes
│   ├── AlgorithmBuilder.java
│   ├── CoverageTracker.java
│   └── Randomness.java
└── examples/           # Example classes for testing
    ├── AddNumbers.java
    ├── Complex.java
    ├── Lift.java
    └── Rational.java
```

## Prerequisites

- **Java 23** (as specified in pom.xml)
- **Maven 3.6+**
- **Git**

## Installation

1. Clone the repository:
```bash
git clone <repository-url>
cd Test-Suite-Minimisation
```

2. Build the project:
```bash
mvn clean compile
```

## Usage

### Command Line Interface

The main application provides a command-line interface with the following options:

```bash
java -jar target/Test-Suite-Minimisation.jar [OPTIONS] <algorithms>
```

#### Options:

- `-c, --class`: The name of the class under test (required)
- `-p, --package`: The package containing the class under test (default: `de.uni_passau.fim.se2.sbse.suite_minimisation.examples`)
- `-f, --max-evaluations`: Maximum number of fitness evaluations (default: 1000)
- `-r, --repetitions`: Number of search repetitions to perform (default: 10)
- `-s, --seed`: Use a fixed RNG seed for reproducible results

#### Algorithms:

- `NSGA2`: Non-dominated Sorting Genetic Algorithm II
- `GA`: Genetic Algorithm
- `RANDOM`: Random Search

#### Examples:

```bash
# Run NSGA-II on AddNumbers class with 5000 max evaluations
java -jar target/Test-Suite-Minimisation.jar -c AddNumbers -f 5000 NSGA2

# Run multiple algorithms on Complex class with 10 repetitions
java -jar target/Test-Suite-Minimisation.jar -c Complex -r 10 NSGA2 GA RANDOM

# Run with fixed seed for reproducible results
java -jar target/Test-Suite-Minimisation.jar -c Lift -s 42 NSGA2
```

### Programmatic Usage

You can also use the algorithms programmatically:

```java
import de.uni_passau.fim.se2.sbse.suite_minimisation.algorithms.NSGA2;
import de.uni_passau.fim.se2.sbse.suite_minimisation.utils.AlgorithmBuilder;

// Create algorithm builder
AlgorithmBuilder builder = new AlgorithmBuilder(random, stoppingCondition, coverageMatrix);

// Build and run NSGA-II
NSGA2<BinaryChromosome> nsga2 = builder.buildNSGA2();
List<BinaryChromosome> solutions = nsga2.findSolution();
```

## Testing

Run the test suite:

```bash
mvn test
```

Run with coverage report:

```bash
mvn jacoco:report
```

The coverage report will be generated in `target/site/jacoco-ut/`.

## Coverage Matrices

The project includes pre-computed coverage matrices for example classes in the `coverage_matrices/` directory:

- `AddNumbers.txt`: Simple arithmetic operations
- `Complex.txt`: Complex number operations
- `Lift.txt`: Elevator control system
- `Rational.txt`: Rational number arithmetic

## Algorithm Details

### NSGA-II

The NSGA-II implementation provides multi-objective optimization with:
- **Population size**: 250 individuals
- **Non-dominated sorting**: Fast non-dominated sorting algorithm
- **Crowding distance**: Diversity preservation mechanism
- **Binary tournament selection**: Selection strategy
- **Single-point crossover**: Genetic recombination operator
- **Bit-flip mutation**: Mutation operator

### Genetic Algorithm

Single-objective genetic algorithm with configurable:
- Population size
- Selection strategy
- Crossover and mutation operators
- Stopping conditions

### Random Search

Baseline random search algorithm for comparison purposes.

## Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests for new functionality
5. Ensure all tests pass
6. Submit a pull request

## Development

### Adding New Algorithms

1. Implement the `SearchAlgorithm` interface
2. Add the algorithm type to `SearchAlgorithmType` enum
3. Update the `AlgorithmBuilder` class
4. Add corresponding tests

### Adding New Fitness Functions

1. Extend the `FitnessFunction` abstract class
2. Implement the `evaluate` method
3. Add tests for the new fitness function

## Dependencies

- **JUnit 5**: Testing framework
- **Picocli**: Command-line interface parsing
- **JaCoCo**: Code coverage analysis
- **Pitest**: Mutation testing

## License

This project is developed as part of academic coursework at the University of Passau.

## Contact

For questions or issues related to this project, please contact the development team or create an issue in the repository.

## Academic Context

This project is developed as part of the **Search-Based Software Engineering** course at the **University of Passau**, Faculty of Computer Science and Mathematics. It demonstrates the application of search algorithms to software engineering problems, specifically test suite minimisation.

The project showcases:
- Implementation of state-of-the-art search algorithms
- Multi-objective optimization techniques
- Software testing and quality assurance
- Maven-based project management
- Comprehensive testing strategies 