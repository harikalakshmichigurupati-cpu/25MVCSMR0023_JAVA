package week2;


class Car {
    String brand;
    String color;
    int speed;

    void drive() {
        System.out.println("Car is moving");
    }
}

public class Car_class {
    public static void main(String[] args) {
        Car obj = new Car();

        obj.brand = "BMW";
        obj.color = "Black";
        obj.speed = 120;

        System.out.println(obj.brand);
        obj.drive();
    }
}
