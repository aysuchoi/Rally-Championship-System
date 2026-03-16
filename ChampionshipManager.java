import java.util.ArrayList;
import java.util.List;

public class ChampionshipManager {
    
    private static ChampionshipManager instance;
    
    public static int totalDrivers = 0;
    public static int totalRaces = 0;

    private List<Driver> drivers;
    private List<RaceResult> races;

    private ChampionshipManager() {
        drivers = new ArrayList<>();
        races = new ArrayList<>();
    }

    /**
     * @return the single ChampionshipManager instance
     */
    public static ChampionshipManager getInstance() {
        if (instance == null) {
            instance = new ChampionshipManager();
        }
        return instance;
    }

    /**
     * @param driver the driver to register
     */
    public void registerDriver(Driver driver) {
        drivers.add(driver);
        totalDrivers++; 
    }

    /**
     * @param result the race result to add
     */
    public void addRaceResult(RaceResult result) {
        races.add(result);
        totalRaces++; 
    }


    /**
     */
    public static void printChampionshipStandings() {
        ChampionshipManager manager = getInstance();
        
        manager.drivers.sort((d1, d2) -> Integer.compare(d2.getTotalPoints(), d1.getTotalPoints()));
        
        int position = 1;
        for (Driver driver : manager.drivers) {
            System.out.println(position + ". " + driver.getName() + " (" + driver.getCountry() + "): " + driver.getTotalPoints() + " points");
            position++;
        }
    }

    /**
     * @return the driver with the most points
     */
    public static Driver getLeadingDriver() {
        ChampionshipManager manager = getInstance();
        if (manager.drivers.isEmpty()) return null;
        
        Driver leader = manager.drivers.get(0);
        for (Driver driver : manager.drivers) {
            if (driver.getTotalPoints() > leader.getTotalPoints()) {
                leader = driver;
            }
        }
        return leader;
    }

    /**
     * @return total points
     */
    public static int calculateTotalChampionshipPoints() {
        int totalPoints = 0;
        for (Driver driver : getInstance().drivers) {
            totalPoints = totalPoints + driver.getTotalPoints();
        }
        return totalPoints;
    }

    /**
     * @return list of drivers
     */
    public List<Driver> getDrivers() {
        return drivers;
    }
}