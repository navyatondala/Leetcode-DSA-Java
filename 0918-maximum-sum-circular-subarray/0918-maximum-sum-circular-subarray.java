class Solution {
    public int maxSubarraySumCircular(int[] nums) {
        int n = nums.length;
        int totalSum = 0;
        int CurrMax = 0;
        int MaxSum = nums[0];
        int CurrMin = 0;
        int MinSum = nums[0];
        for(int num: nums){
            CurrMax = Math.max(CurrMax+num, num);
            MaxSum = Math.max(CurrMax, MaxSum);

            CurrMin = Math.min(CurrMin+num, num);
            MinSum = Math.min(MinSum, CurrMin);
            totalSum += num;
            
        }
        if(MaxSum < 0){
            return MaxSum;
        }
        return Math.max(MaxSum, totalSum - MinSum);
        
        
    }
}