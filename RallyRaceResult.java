import java.util.HashMap;
import java.util.Map;

/**
 */
public class RallyRaceResult implements RaceResult {
    private String raceName;
    private Map<Integer, DriverResult> results;

    public RallyRaceResult(String raceName) {
        this.raceName = raceName;
        this.results = new HashMap<>();
    }

    @Override
    public String getRaceName() {
        return raceName;
    }

    @Override
    public void recordResult(Driver driver, int position, int points) {
       
        driver.addPoints(points);
        results.put(position, new DriverResult(driver, points));
    }

    @Override
    public void printResults() {
        System.out.println("Race: " + raceName);
       
        for (int i = 1; i <= results.size(); i++) {
            if (results.containsKey(i)) {
                DriverResult dr = results.get(i);
                System.out.println("Position " + i + ": " + dr.driver.getName() + " - " + dr.points + " points");
            }
        }
    }
    
    /**
     */
    private class DriverResult {
        Driver driver;
        int points;
        
        DriverResult(Driver driver, int points) {
            this.driver = driver;
            this.points = points;
        }
    }
}