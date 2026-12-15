void main() {
    Car car = new Car(4, 140, 3);
    Bike bike = new Bike(2, 210, true);

    Transport[] transports = {car, bike};
    for (Transport transport : transports) {
        transport.move();
    }

    CoffeeMachine coffeeMachine = new CoffeeMachine("LG");
    Washable[] washables = {car, bike, coffeeMachine};
    for (Washable washable : washables) {
        washable.wash();
    }
}
