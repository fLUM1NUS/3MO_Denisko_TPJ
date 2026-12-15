public class CoffeeMachine implements Washable {
    private String brend;

    public CoffeeMachine(String brend) {
        this.brend = brend;
    }

    public String getBrend() {return brend;}
    public void setBrend(String brend) {this.brend = brend;}

    @Override
    public void wash() {
        System.out.println("Coffee machine was washed");
    }

}
