public class MyInfo {

    public static void main(String[] args) {
        Me me1 = new Me();
        me1.name = "Mo";
        me1.age = 25;
        me1.hobby = "coding";

        me1.myname();

    } 
}

class Me {
    String name;
    int age;
    String hobby;
    
    void myname() {
        System.out.println("My name is " + name);
    }
}