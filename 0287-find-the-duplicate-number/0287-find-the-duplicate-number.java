class Solution {
    public int findDuplicate(int[] nums) {
        int n = nums.length;
        int l = 0;
        HashSet<Integer> set = new HashSet<>();
        for(int r=0; r<n; r++){
            if(set.contains(nums[r])){
                return nums[r];
            }
            set.add(nums[r]);
        }
       return -1;
    }
}