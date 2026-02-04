public enum City {
    HEIDELBERG(100000),
    MANNHEIM(300000),
    STUTTGART(500000),
    KARLSRUHE(330000),
    FREIBURG(200000);

    private final int population;

    City(int population) {
        this.population = population;
    }

    public double getPopulation() {
        return population;
    }
}
