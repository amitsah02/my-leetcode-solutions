class Solution {
    public boolean isPalindrome(int x) {
        int rev =0;
        if (x<0 || (x%10 ==0 && x !=0))
          return false;

          while(x>rev){
            int lst_digit = x%10;
            rev = rev * 10 + lst_digit;
            x /= 10;
          }
          return x==rev || x== rev /10 ;
        
    }
}