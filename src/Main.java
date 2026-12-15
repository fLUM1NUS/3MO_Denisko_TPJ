void main() {
    Car car = new Car("Toyota", 150);
    Driver driver = new Driver("Tom");
    car.setDriver(driver);

    // driver, engine есть

    car = null;
    // driver есть, engine нет
}
