public abstract class vehicle {
    private driver driver;
    private String brand;
    private  int year;
    public void setDriver(driver driver) {
        this.driver = driver;
    }
    public vehicle(String brand, int year) {
        this.brand = brand;
        this.year = year;
    }
    public String getBrand() {
        return brand;
    }
    public int getYear() {
        return year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo() {
        System.out.println("Brand: " + brand);
        System.out.println("Year: " + year);

        if (driver != null) {
            driver.displayDriverInfo();
        } else {
            System.out.println("No driver assigned.");
        }
    }
}

