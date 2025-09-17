package lamdaExpression;
@FunctionalInterface
interface  A {
    int subtract(int a , int b);
   
}
interface CheckEven{
    boolean isEven(int n);
}
public class TestLambda {
    public static void main(String[] args) {
        A ad = (a,b) -> (a-b);
        CheckEven test = (n) -> (n%2 == 0);
        System.out.println(test.isEven(4));
        System.out.println(ad.subtract(3, 4));
    }

}
