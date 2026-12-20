class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int n = cardPoints.length;
        int sum = 0;
       
        for(int i=0; i<k; i++){
            sum += cardPoints[i];
            
        }
        int maxsum = sum;
        for(int i=1; i<=k; i++){
            sum += cardPoints[n-i];
            sum -= cardPoints[k-i];
            maxsum = Math.max(maxsum, sum);

        }
        return maxsum;
    }
}