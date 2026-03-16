import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 */
public class ChampionshipStatistics {

    private ChampionshipStatistics() {}

    /**
     * @return the average points
     */
    public static double calculateAveragePointsPerDriver() {
        if (ChampionshipManager.totalDrivers == 0) return 0.0;
        
        int totalPoints = ChampionshipManager.calculateTotalChampionshipPoints();
        return (double) totalPoints / ChampionshipManager.totalDrivers;
    }

    /**
     * @return the name of the most successful country
     */
    public static String findMostSuccessfulCountry() {
        List<Driver> drivers = ChampionshipManager.getInstance().getDrivers();
        if (drivers.isEmpty()) return "No drivers registered";

        Map<String, Integer> countryPoints = new HashMap<>();

      
        for (Driver driver : drivers) {
            String country = driver.getCountry();
            int points = driver.getTotalPoints();
            countryPoints.put(country, countryPoints.getOrDefault(country, 0) + points);
        }

        String topCountry = "";
        int maxPoints = -1;

        for (Map.Entry<String, Integer> entry : countryPoints.entrySet()) {
            if (entry.getValue() > maxPoints) {
                maxPoints = entry.getValue();
                topCountry = entry.getKey();
            }
        }

        return topCountry;
    }

    /**
     * @return total races
     */
    public static int getTotalRacesHeld() {
        return ChampionshipManager.totalRaces;
    }
}