class Solution {
    public int[] twoSum(int[] nums, int target) {
       HashMap<Integer, Integer> map = new HashMap<>();
       int n = nums.length;
       for(int i=0; i<n; i++){
        int first = nums[i];
        int second = target - first;
        if(map.containsKey(second)){
            return new int[]{map.get(second),i};
        } 
        map.put(first,i);
       }
       return new int[]{};
        
    }
}