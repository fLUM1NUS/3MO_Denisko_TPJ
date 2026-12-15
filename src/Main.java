void main() {
    Car car = new Car(4, 140, 3);
    car.move();

    Bike bike = new Bike(2, 210, true);
    bike.move();
    System.out.println("luggage: " + bike.hasLuggage());
    try {
        bike.installLuggage();
    } catch (Exception e) {
        System.out.println("Luggage is already set");
    }
    bike.uninstallLuggage();
    System.out.println("luggage: " + bike.hasLuggage());

}
