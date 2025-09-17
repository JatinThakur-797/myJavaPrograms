package collectionAndgenerics.Map;

import java.util.HashMap;
import java.util.Map;

public class TestMap {
    public static void main(String[] args) {
        Map<String, Integer> map = new HashMap<>();
        map.put("Jatin" , 100);
        map.put("Piyush" , 97);
        map.put("RitikRaj" , 80);
        map.put("Prince", 0);
        
        if(map.containsKey("Piyush")){
            System.out.println("Piyush is passed marks :" + map.get("Piyush"));
        }
        for (String key : map.keySet()) {
            System.out.printf("%s : %d \n", key , map.get(key));
        }
    }
}
