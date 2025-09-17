package collectionAndgenerics.Set;


import java.util.HashSet;
import java.util.Set;

import collectionAndgenerics.queue.Run;

public class TestSet {
    public static void main(String[] args) {
        Set<Integer> set = new HashSet<>();
        set.add(1);
        set.add(2);
        set.add(3);
        set.add(4);
        set.add(5);
        
        boolean isSet = set.add(3);
        Run.print(set);
        if(isSet){
            System.out.println("\nValue added");
        }
        else{
            System.out.println("\nValue not added");
        }
        Run.print(set);
    }
}
