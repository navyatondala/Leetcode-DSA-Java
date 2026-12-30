class Solution {
    public int minEatingSpeed(int[] piles, int H) {
         int l = 1;
         int h = 0;
         for(int pile: piles){
            h = Math.max(h,pile);
         }
         int ans = h;
         while(l<=h){
            int mid = l+(h-l)/2;
            long hrs = 0;
            for(int pile : piles){
                hrs += (pile+mid-1)/mid;
            }
            if(hrs<=H){
                ans = mid;
                h = mid - 1;
            }else{
                l = mid + 1;
            }
         }
        return ans;
    }
}

    