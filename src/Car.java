public class Car extends Vehicle {
   private int numberOfDoors;

    public Car (String brand, int numberOfDoors) {
        super(brand);
        this.numberOfDoors = numberOfDoors;
    }
    void displayCarInfo(){
        System.out.println("Brand: " + displayBrand() + "\n"+
                "Number of doors: " + numberOfDoors);
    }
}
