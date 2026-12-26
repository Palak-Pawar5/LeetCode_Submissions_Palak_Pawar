class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int range=0, arrSum=0;
        range= n*(n+1)/2;
        for(int i=0; i<n; i++){
            arrSum = arrSum + nums[i];
        }
        return range-arrSum;
    }
}