public class Vehicle {
    String brand;

    Vehicle (String brand) {
        this.brand = brand;
    }
   public String displayBrand(){
        return brand;
    }
    public void br(){
        System.out.println("Brand: " + displayBrand());
    }
}
