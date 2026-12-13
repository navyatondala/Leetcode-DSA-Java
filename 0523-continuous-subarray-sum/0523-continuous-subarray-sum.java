class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer, Integer> map = new HashMap<>();
        map.put(0,-1);
        int n = nums.length;
        int prefixSum = 0;
        for(int r=0; r<n; r++){
            prefixSum += nums[r];
            int rem = prefixSum % k;
            if(map.containsKey(rem)){
                if(r-map.get(rem)>=2){
                    return true;

                }
                
            } else{
                 map.put(rem,r);
            }
            
        }

        return false;
    }
}