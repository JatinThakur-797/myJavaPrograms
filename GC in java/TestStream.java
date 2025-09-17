
import java.util.Arrays;
import java.util.List;

public class TestStream {
   public static void main(String[] args) {
    
       List<Integer> l1 = Arrays.asList(2,4,3,1,6,5,7,8,9);
        l1.stream()
        .sorted()
        .filter(n->n%2==0)
        .map(n->2*n)
        .forEach(n->System.out.println(n));
    }
       
}
