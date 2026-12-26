import java.util.*;
class Solution {
    public int[] twoSum(int[] numbers, int target) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i< numbers.length;i++){
            int complement = target - numbers[i];
            if(map.containsKey(complement)){
               return new int[]{map.get(complement),1+i};

            }else{
                map.put(numbers[i],1+i);
            }
        }
        return new int[]{};
        
    }
}