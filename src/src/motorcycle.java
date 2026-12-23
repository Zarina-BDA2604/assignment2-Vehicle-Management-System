public class motorcycle extends vehicle {
    private boolean hasSidecar;
    public motorcycle(String brand, int year, boolean hasSidecar) {
        super(brand, year);
        this.hasSidecar = hasSidecar;
    }
    @Override
    public void startEngine() {
        System.out.println("Motorcycle engine started.");
    }
    @Override
    public void stopEngine() {
        System.out.println("Motorcycle engine stopped.");
    }
}
