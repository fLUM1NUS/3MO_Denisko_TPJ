abstract public class Transport {

    protected int wheel;
    protected int maxSpeed;

    public Transport(int wheel, int maxSpeed) {
        this.wheel = wheel;
        this.maxSpeed = maxSpeed;
    }

    public int getWheel() {return wheel;}
    public void setWheel(int wheel) {this.wheel = wheel;}
    public int getMaxSpeed() {return maxSpeed;}
    public void setMaxSpeed(int maxSpeed) {this.maxSpeed = maxSpeed;}

    abstract public void move();

}
