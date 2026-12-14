class Solution {
    public boolean isPalindrome(int x) {
        int digit;
        int rev=0;
        int original=x;
        if ( x == 0){
            return true;
        }
        while(x > 0){
            digit = x % 10;
            rev = rev * 10 + digit;
            x = x / 10;
        }
        if(original == rev){
            return true;
        }else{
            return false;
        }
        //return true;
    }
}