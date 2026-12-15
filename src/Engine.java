public class Engine {

    private int power;

    public int getPower() {return power;}
    public void setPower(int power) {this.power = power;}

    public Engine(int power) {
        this.power = power;
    }
    public void start() {
        System.out.println("Starting Engine");
    }
}
