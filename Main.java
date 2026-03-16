/**
 */
public class Main {
    public static void main(String[] args) {
        ChampionshipManager manager = ChampionshipManager.getInstance();
        Driver ogier = new Driver("Sébastien Ogier", "France");
        Driver rovanpera = new Driver("Kalle Rovanperä", "Finland");
        Driver tanak = new Driver("Ott Tänak", "Estonia");
        Driver neuville = new Driver("Thierry Neuville", "Belgium");

        manager.registerDriver(ogier);
        manager.registerDriver(rovanpera);
        manager.registerDriver(tanak);
        manager.registerDriver(neuville);

        GravelCar gravelCar = new GravelCar("Toyota", "GR Yaris", 275, 5.5);
        AsphaltCar asphaltCar = new AsphaltCar("Hyundai", "i20 N", 250, 14.666667);

        ogier.setCar(gravelCar);
        rovanpera.setCar(gravelCar);

        RallyRaceResult finland = new RallyRaceResult("Rally Finland (Jyväskylä)");
        finland.recordResult(ogier, 1, 25);
        finland.recordResult(tanak, 2, 18);
        finland.recordResult(rovanpera, 3, 15);
        finland.recordResult(neuville, 4, 12);
        manager.addRaceResult(finland);

        ogier.setCar(asphaltCar);
        rovanpera.setCar(asphaltCar);

        RallyRaceResult monteCarlo = new RallyRaceResult("Monte Carlo Rally (Monaco)");
        monteCarlo.recordResult(rovanpera, 1, 25);
        monteCarlo.recordResult(neuville, 2, 18);
        monteCarlo.recordResult(ogier, 3, 15);
        monteCarlo.recordResult(tanak, 4, 12);
        manager.addRaceResult(monteCarlo);

        ChampionshipManager.printChampionshipStandings();

        System.out.println("\n===== CHAMPIONSHIP LEADER =====");
        Driver leader = ChampionshipManager.getLeadingDriver();
        if (leader != null) {
            System.out.println(leader.getName() + " with " + leader.getTotalPoints() + " points");
        }

        System.out.println("\n===== CHAMPIONSHIP STATISTICS =====");
        System.out.println("Total Drivers: " + ChampionshipManager.totalDrivers); // [cite: 60]
        System.out.println("Total Races: " + ChampionshipStatistics.getTotalRacesHeld()); // [cite: 61]
        System.out.printf("Average Points Per Driver: %.2f\n", ChampionshipStatistics.calculateAveragePointsPerDriver()); // [cite: 62]
        System.out.println("Most Successful Country: " + ChampionshipStatistics.findMostSuccessfulCountry()); // [cite: 62]
        System.out.println("Total Championship Points: " + ChampionshipManager.calculateTotalChampionshipPoints()); // [cite: 63]

        System.out.println("\n===== RACE RESULTS =====");
        finland.printResults();
        System.out.println();
        monteCarlo.printResults();

        System.out.println("\n===== CAR PERFORMANCE RATINGS =====");
        System.out.println("Gravel Car Performance: " + gravelCar.calculatePerformance());
        System.out.printf("Asphalt Car Performance: %.1f\n", asphaltCar.calculatePerformance());
    }
}