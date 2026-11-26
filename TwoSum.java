
import java.util.HashMap;
import java.util.Map;

  
  class TwoSum {

  public static int[] TwoNumberAdd(int[] nums, int target) {
        Map<Integer, Integer> abhi = new HashMap<>();

        for(int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];
            if(abhi.containsKey(needed)) {
                return new int[]{abhi.get(needed), i};
            }

            abhi.put(nums[i], i);
        }   
        throw new IllegalArgumentException("No two sum solution found");
    }

  }

