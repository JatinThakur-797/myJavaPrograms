package calculateArea;

public class Square extends Shape{
    int side ;
    Square(int side){
        this.side = side;
    }
    @Override
    public double calculateArea(){
        return side*side;
        
    }
}
