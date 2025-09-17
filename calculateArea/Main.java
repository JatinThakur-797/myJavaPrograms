package calculateArea;

public class Main {
    public static void main(String[] args) {
        Shape C1 = new Circle(20);
        Shape S1 = new Square(4);

    System.out.println("The Area of Circle :" + C1.calculateArea());
    System.out.println("The Area of Square :" + S1.calculateArea());
    }
}
