public abstract class Vehicle implements Transport {
    private int noOfTyre;
    Vehicle(int noOfTyre){
        this.noOfTyre = noOfTyre;
    }
    abstract void startSound();
    public int getNoOfTyre(){
        return noOfTyre;
    }
}
