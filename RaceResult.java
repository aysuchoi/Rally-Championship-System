/**
 */
public interface RaceResult {
    String getRaceName();
    void recordResult(Driver driver, int position, int points);
    void printResults(); 
}