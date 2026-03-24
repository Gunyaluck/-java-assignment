public class MusicPlayer {
    public static void main(String[] args) {
        CDPlayer cdPlayer1 = new CDPlayer("Sony");

        Smartphone smartphone1 = new Smartphone("Apple");

        cdPlayer1.connect();
        cdPlayer1.info();
        cdPlayer1.play();
        //หน้าตาเหมือนกัน มี .connect(); .info(); .play(); แต่ใช้ไม่เหมือน>> ให้ผลลัพไม่เหมือนกัน >>> เรียกว่า polymorphism
        smartphone1.connect();
        smartphone1.info();
        smartphone1.play();
    }
}

interface Playable {
    void play();
}

abstract class MusicDevice {
    String brand; //ใช้ protected ก็ได้

    MusicDevice(String brand){
        this.brand = brand;
    }

    void info() {
        System.out.println("เครื่องเล่นเพลงยี่ห้อ" + brand);
    }

    //abstract ประกาศไว้ โดยที่ไม่มีbody
    abstract void connect(); //เป็นclass มันเอง ถ้าเป็น class ลูก(มี extends)/มี implements ต้องใส่ @override ขึ้นต้น แล้วเอา abstract ออก
}

class CDPlayer extends MusicDevice implements Playable{

    CDPlayer (String brand) { //ต้องมีเพราะ MusicDevice เป็น abstract 
        super(brand);
    }

    void connect(){ // แม่มีabstract กี่อันลูกต้องเอามาให้หมด เพราะลูกไม่เป็น abstract แต่ถ้าลูกเป็น abstract ลูกก็ไม่จำเป็นต้องมีabstract ของแม่ทั้งหมด
        System.out.println("เชื่อมต่อแผ่น CD...");
    }

    public void play(){ //ต้องมีอยู่ในลูกทุกอัน เพราะเป็น interface
        System.out.println("กำลังเล่นเพลงจาก CD");
    }
}

class Smartphone extends MusicDevice implements Playable{

    Smartphone (String brand) { //ต้องมีเพราะ MusicDevice เป็น abstract 
        super(brand);
    }

    public void connect(){
        System.out.println("เชื่อมต่อผ่าน Bluetooth...");
    }

    public void play(){
        System.out.println("กำลังเล่นเพลงจาก Spotify");
    }
}