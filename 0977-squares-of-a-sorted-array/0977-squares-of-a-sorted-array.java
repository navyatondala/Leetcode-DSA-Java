class Solution {
    public int[] sortedSquares(int[] nums) {

        int n = nums.length;
        int[] sqr = new int[n];

        int i = 0;
        int j = n - 1;
        int k = n - 1;

        while(i <= j) {

            int left = nums[i] * nums[i];
            int right = nums[j] * nums[j];

            if(left > right) {
                sqr[k] = left;
                i++;
            }
            else {
                sqr[k] = right;
                j--;
            }

            k--;
        }

        return sqr;
    }
}