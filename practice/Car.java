public class Car extends Vehicle {
    
    @Override
    public void go(){
        System.out.println(" we a going to indore");
    }
    @Override
    public void startSound(){
        System.out.println("Wroom wromm ");
    }
    Car(){
        super(4);
    }
}
