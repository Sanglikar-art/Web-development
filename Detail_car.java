public class Detail_car {
    public static void main(String[] args) {
        // Create an instance of Detail_car
        Detail_car car = new Detail_car("Toyota", "Camry", 2020);

        // Display car details
        System.out.println("Car Name: " + car.getCarName());
        System.out.println("Car Model: " + car.getCarModel());
        System.out.println("Car Year: " + car.getCarYear());
    }
    private String carName;
    private String carModel;
    private int carYear;

    public Detail_car(String carName, String carModel, int carYear) {
        this.carName = carName;
        this.carModel = carModel;
        this.carYear = carYear;
    }

    public String getCarName() {
        return carName;
    }

    public void setCarName(String carName) {
        this.carName = carName;
    }

    public String getCarModel() {
        return carModel;
    }

    public void setCarModel(String carModel) {
        this.carModel = carModel;
    }

    public int getCarYear() {
        return carYear;
    }

    public void setCarYear(int carYear) {
        this.carYear = carYear;
    }
}