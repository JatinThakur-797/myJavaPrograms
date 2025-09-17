package calculateArea;

public class Circle extends Shape {
    int radius ;
    public final double PI = 3.14159;
    Circle(int radius){
        this.radius  = radius;
    }
    @Override
    public double calculateArea(){
        return 2*PI*radius;
    }
}
