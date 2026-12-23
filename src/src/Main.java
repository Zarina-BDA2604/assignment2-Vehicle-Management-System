public class Main {
    public static void main(String[] args) {
        driver driver1 = new driver("Nurkanat", "12345");
        driver driver2 = new driver("Aseem", "67890");
        driver driver3 = new driver("Dina/Omar", "54321");
        car car1 = new car("BMW", 2022, 4, "Petrol");
        motorcycle motorcycle1 = new motorcycle("Yamaha", 2023, true);
        truck truck1 = new truck("Volvo", 2020, 15.5, 6);
        car1.setDriver(driver1);
        motorcycle1.setDriver(driver2);
        truck1.setDriver(driver3);
        vehicle[] vehicles = {car1, motorcycle1, truck1};
        for (vehicle v : vehicles) {
            System.out.println("\n------------------------");
            v.startEngine();
            v.displayInfo();
            v.stopEngine();
            System.out.println("------------------------");
        }
    }
}
