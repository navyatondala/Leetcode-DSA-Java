class Solution {
    public int maxSubArray(int[] nums) {
      int MaxSum = nums[0];
      int currsum = 0;
      for(int num:nums){
        currsum += num;
        MaxSum = Math.max(MaxSum,currsum);
        if(currsum<0){
            currsum=0;
        }
      }
      return MaxSum;
    }
}