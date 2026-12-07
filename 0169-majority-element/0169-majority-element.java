class Solution {
    public int majorityElement(int[] nums) {
        int n = nums.length;
        int count = 0;
        int numbers = 0;
        for(int i=0;i<n;i++){
            if(count == 0){
               numbers = nums[i];
            }
            if(nums[i] == numbers){
                count++;
            }  else{
                count--;
            }     
            }
        return numbers;
    }
}