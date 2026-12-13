class Solution {
    public int reverse(int x) {
        int rev=0;
        int digit;
        while(x != 0){
            digit= x % 10;           //gives reminder
             if (rev > Integer.MAX_VALUE / 10 ||
                (rev == Integer.MAX_VALUE / 10 && digit > 7)) {
                return 0;
            }

            if (rev < Integer.MIN_VALUE / 10 ||
                (rev == Integer.MIN_VALUE / 10 && digit < -8)) {
                return 0;
            }
            rev = rev * 10 + digit;   //reverse logic
            x= x /10;                //remove last digit
        }
        return rev;
    }
}