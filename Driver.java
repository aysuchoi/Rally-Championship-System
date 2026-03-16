/**
 */
public class Driver {
    private String name;
    private String country;
    private int totalPoints;
    private RallyCar car; 

    /**
     * @param name 
     * @param country 
     */
    public Driver(String name, String country) {
        this.name = name;
        this.country = country;
        this.totalPoints = 0;
    }

    /**
     * @return 
     */
    public String getName() {
        return name;
    }

    /**
     * @param name 
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * @return 
     */
    public String getCountry() {
        return country;
    }

    /**
     * @param country 
     */
    public void setCountry(String country) {
        this.country = country;
    }

    /**
     * @return 
     */
    public int getTotalPoints() {
        return totalPoints;
    }

    /**
     * @param points 
     */
    public void addPoints(int points) {
        this.totalPoints = this.totalPoints + points;
    }

    /**
     * * @param car the new car
     */
    public void setCar(RallyCar car) {
        this.car = car;
    }

    /**
     * @return car
     */
    public RallyCar getCar() {
        return car;
    }
}