public class MyCarInfo {
    public static void main(String[] args) {
        Car car1 = new Car();
        car1.setBrand("Toyota");
        car1.setSpeed(120);

        car1.displayInfo();
    }
}


class Car {
    private String brand;
    private int speed;

    //setter
    public void setBrand(String newBrand) {
        brand = newBrand;
    }

    //getter
    public String getBrand(){
        return brand;
    }

    //setter
    public void setSpeed(int newSpeed) {
        if(newSpeed >=0) {
            speed = newSpeed;
        } else {
            System.out.println("Speed must be positive!!");
        }
    }

    //getter
    public int getSpeed(){
        return speed;
    }

    public void displayInfo() {
        System.out.println("Car brand: " + brand + "," + "Speed: " + speed + " km/h");
    }
}