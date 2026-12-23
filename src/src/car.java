public class car extends vehicle {
        private int doors;
        private String fuelType;
        public car(String brand, int year, int doors, String fuelType) {
            super(brand, year);
            this.doors = doors;
            this.fuelType = fuelType;
        }
        @Override
        public void startEngine() {
            System.out.println("Car engine started.");
        }
        @Override
        public void stopEngine() {
            System.out.println("Car engine stopped.");
        }
}
