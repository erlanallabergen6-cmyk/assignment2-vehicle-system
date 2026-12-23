public class Main {
    public static void main(String[] args) {
        Vehicle car = new Car("LEXUS 570", 2022, 4, "Petrol");
        Vehicle motorcycle = new Motorcycle("Yamaha MT-01", 2021, false);
        Vehicle truck = new Truck("Volvo FH16", 2020, 25.5, 4);

        Driver driver1 = new Driver("Ulan", "KZ-102938");
        Driver driver2 = new Driver("Dana", "KZ-564738");
        Driver driver3 = new Driver("Nurzhenis","KZ-269010");

        car.setDriver(driver1);
        motorcycle.setDriver(driver3);
        truck.setDriver(driver2);
        Vehicle[] vehicles = { car, motorcycle, truck };

        for (Vehicle v : vehicles) {
            if (v == null) {
                continue;
            }
            System.out.println("====================================");
            v.startEngine();
            v.displayInfo();
            v.displayDriver();
            v.stopEngine();
        }
        System.out.println("====================================");
    }
}
