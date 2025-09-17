public class Main {
    public static void main(String[] args) {
        Vehicle car1 = new Car();
        car1.go();
        car1.startSound();
        System.out.println("No of Tyre :" + car1.getNoOfTyre());
    }
}
