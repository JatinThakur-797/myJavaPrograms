package collectionAndgenerics.ArrayList;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import collectionAndgenerics.queue.Run;

class TestingList {
    public static void main(String[] args) {
        List<String> l1 = new ArrayList<>();
        l1.add("Jatin ");
        l1.add("Thakur");
        Collections.sort(l1);
        List<Integer> l2 = new ArrayList<>();
        Collections.addAll(l2, 1,2,6, 7, 3,0,4,5);
        Collections.sort(l2);
        Collections.reverse(l2);
       Run.print(l2);
       System.out.println();
        System.out.println(Collections.binarySearch(l2, 4));
       
        Collections.shuffle(l2);
        // l1.add(1 , "Bharat");
        // if(  l1.contains("Bharat") ){
        //     System.out.println("Bharat is Exist in index :" + l1.indexOf("Bharat"));
        // }
        for (int i : l2) {
            System.out.print(i + " ");
        }
        


    }
}
