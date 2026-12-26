import java.util.*;
class Solution {
    public int[] twoSum(int[] nums, int target) {
      HashMap<Integer, Integer> map = new HashMap<>();
    //   int ans[] = new int[2];
      for(int i =0; i<nums.length; i++){
        int seen = target - nums[i];
        if(map.containsKey(seen)){
            // found the pairs 
            return new int[]{map.get(seen),i};
            // ans[1] = i;
        }else{
            map.put(nums[i],i);
        }
          
      }
      return new int[]{};


    }
}