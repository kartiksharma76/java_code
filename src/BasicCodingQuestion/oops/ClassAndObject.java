package BasicCodingQuestion.oops;

class Car {
    String color;
    int speed;

    void drive() {
        System.out.println(color + " car has been started");
    }
}

public class ClassAndObject {

    public static void main(String[] args) {

        Car c1 = new Car();

        c1.color = "Red";
        c1.speed = 100;

        c1.drive();

        System.out.println("Speed: " + c1.speed);
    }
}