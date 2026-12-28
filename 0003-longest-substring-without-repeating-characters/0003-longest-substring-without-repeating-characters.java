import java.util.*;
class Solution {
    public int lengthOfLongestSubstring(String s) {
       HashMap <Character, Integer> map = new HashMap<>();
       
       int  j = 0;
       int i = 0;
       int maxCount = 0;

          while(j<s.length()){
          char ch = s.charAt(j);
           map.put(ch, map.getOrDefault(ch,0)+ 1);

           while(map.get(ch)>1){
               char left = s.charAt(i);
               map.put(left, map.get(left)-1);
                
                i++;
           } 

            maxCount = Math.max(maxCount,j-i+1);
               j++;
         
       }

       return maxCount;
        
    }
}