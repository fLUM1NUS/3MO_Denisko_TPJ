public class Car {
    private String brand;
    private final Engine engine;
    private Driver driver;

    public Car(String brand, int enginePower) {
        this.brand = brand;
        this.engine = new Engine(enginePower); // композиция
    }
    public String getBrand() {return brand;}
    public void setBrand(String brand) {this.brand = brand;}
    public Engine getEngine() {return engine;}
    public Driver getDriver() {return driver;}
    public void setDriver(Driver driver) {
        this.driver = driver; // агрегация
    }


}
