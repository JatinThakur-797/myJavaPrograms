package enums;
enum Color{
Red , Green , Yellow;
}
enum Planet{
    Earth(0.5698) , Mars(0.0693), Jupiter(1.598);
    private double mass;

    Planet(double mass){
        this.mass  = mass;
    
    }
    public double getmass(){
        return mass;
    }
}
public class TestEnums {
public static void main(String[] args) {
    Color c = Color.Green;
    System.out.println(c);

    System.out.println(Planet.Earth.getmass());
}

}