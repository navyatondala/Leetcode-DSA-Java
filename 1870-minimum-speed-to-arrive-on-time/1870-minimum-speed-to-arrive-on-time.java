class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int ans = -1;
       int l =1, h=10000000;  //here the speed can be much larger than the max(dist), so took acc to constraints.
       
       
       while(l<=h){
        int spd = l+(h-l)/2;
        double time = 0;
        for(int i=0; i<dist.length; i++){     //wkt we divide each element by mid/speed index and take the min time value
            if(i==dist.length-1){
                time += (double)dist[i]/spd;
            }else{
                time += Math.ceil((double)dist[i]/spd);
            }
        }
        if(time<=hour){
            ans = spd;
            h = spd -1;
        }else{
           l = spd+1;
        }
        
       }
       return ans;
    }
}