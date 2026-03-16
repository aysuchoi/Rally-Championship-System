/**
 */
public class AsphaltCar extends RallyCar {
    private double aerodynamics;

    public AsphaltCar(String make, String model, int horsepower, double aerodynamics) {
        super(make, model, horsepower);
        this.aerodynamics = aerodynamics;
    }

    @Override
    public double calculatePerformance() {
        return getHorsepower() * 1.8 + aerodynamics * 1.5;
    }
}
