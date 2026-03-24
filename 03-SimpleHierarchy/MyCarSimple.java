public class MyCarSimple {
   public static void main(String[] args) {
    Car car = new Car();
    car.setBrand("Toyota");
    
    car.start();
    car.drive();

    Motercycle motercycle = new Motercycle();
    motercycle.setBrand("Honda");

    motercycle.start();
    motercycle.ride();

    Airplane airplane = new Airplane();
    airplane.setBrand("Singapore Airline");

    airplane.start();
    airplane.fly();
   }
}

class Vehicle {
    private String brand; //ใช้ protected เพื่อให้ลูก(ผู้สืบทอด)คือ Car เข้าถึงได้และนำไปใช้ได้

    //setter >> กำหนดชื่อ brand (encapsulation)
    public void setBrand(String brand) { 
        this.brand = brand;
    }

    //getter >> อ่านชื่อ brand (encapsulation)
    public String getBrand(){
        return brand;
    }
    
    void start(){ //ไม่จำเป็นต้องมี public นำหน้า
        System.out.println(brand + " " + "is starting.");
    }
}

class Car extends Vehicle { //ใช้ extend เพื่อบอกว่า Car สืบทอดมากจาก Vehicle
    void drive() {
        System.out.println(getBrand() + " " + "is driving on the road."); //ต้องใช้ getter แทน เพราะประกาศตัวแปรเป็น private ไว้
    }
}

class Motercycle extends Vehicle {
    void ride(){
        System.out.println(getBrand() + " " + "is riding on a country road.");
    }
}

class Airplane extends Vehicle {
    void fly(){
        System.out.println(getBrand() + " " + "is fiying in the sky.");
    }
}