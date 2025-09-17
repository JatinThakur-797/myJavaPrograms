package collectionAndgenerics.queue;

import java.util.Collection;

public class Run {
    public static <E> void  print(Collection<E> coll){
        for (E coll2 : coll) {
            System.out.print(coll2+" ");
        }
    }
}
