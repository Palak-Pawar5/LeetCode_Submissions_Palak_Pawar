class Solution {
    public boolean isPalindrome(int x) {
        int digit;
        int rev=0;
        int original=x;
        if ( x == 0){
            return true;
        }
        while(x!=0){
            digit = x % 10;
            // if (rev > Integer.MAX_VALUE / 10 ||
            //     (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
            //     return false;
            // }
            // if (rev < Integer.MIN_VALUE / 10 ||
            //     (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
            //     return false;
            // }
            rev = rev * 10 + digit;
            x = x / 10;
        }
        if(original == rev){
            if(original >= 1){
                return true;
            }else{
                return false;
            }
        }else{
            return false;
        }
        //return true;
    }
}