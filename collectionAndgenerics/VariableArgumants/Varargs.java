package collectionAndgenerics.VariableArgumants;

public class Varargs {
    public static void main(String[] args) {
      System.out.println(sum(1,2,3,4,5,6,7,8,9,10));
    }
    public static int sum(int... a){
        int sum = 0 ;
        for (int i : a) {
            sum += i;
        }
        return sum;
    }
    
}