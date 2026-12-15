public class Bike extends Transport implements Washable {

    private boolean luggage;

    public Bike(int wheel, int maxSpeed, boolean luggage) {
        super(wheel, maxSpeed);
        this.luggage = luggage;
    }

    public boolean hasLuggage() {return luggage;}

    @Override
    public void move() {
        System.out.println(wheel + " wheels of car " + (luggage ? "with" : "without") + " luggage are moving. Speed is " + maxSpeed);
    }

    public void installLuggage() {
        if (!luggage) {
            luggage = true;
        } else throw  new RuntimeException("Luggage is already set");
    }

    public void uninstallLuggage() {
        if  (luggage) {
            luggage = false;
        } else throw  new RuntimeException("Luggage is not set");
    }

    @Override
    public void wash() {
        System.out.println("Bike was washed");
    }
}
