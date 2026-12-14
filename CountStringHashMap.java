import java.util.HashMap;
import java.util.Map;

class CountStringHashMap {
    public boolean containsDuplicate(int[] nums) {

        Map<Integer, Integer> val = new HashMap<>();
        
        for(int num: nums) {
             if(val.containsKey(num) ) {
                return true;
             }
             val.put(num, val.getOrDefault(num, 0) + 1);
             }
         return false;
        
    }
}


    
