class Solution {
    public String longestPalindrome(String s) {
        String prevPalindrome ="";
        for(int i =0; i<s.length(); i++){
            for(int j = i; j<s.length();j++){
                
              String subStr = s.substring(i,j+1);   

            if(isPalindrome(subStr) && subStr.length()> prevPalindrome.length()){
                prevPalindrome = subStr;
            }
             }

        }
        return prevPalindrome;
        
    }
    public static boolean isPalindrome(String subStr){
        int i =0;
        int j = subStr.length()-1;

        while(i<j){
            if(subStr.charAt(i) != subStr.charAt(j)){
                return false;
            }
            i++;
            j--;
        }
        return true;
    }
}