class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int max = 0;
        int n = s.length();
        for(int i=0; i<k; i++){
            char ch = s.charAt(i);
            if(isvowel(ch)){
                count++;
            }
        }
        max = count;
        for(int j=k; j<n; j++){
            
            if(isvowel(s.charAt(j))){
               count++;
            }
            if(isvowel(s.charAt(j-k))){
               count--;
            }
            max = Math.max(max,count);
            if(max==k){
                return k;
            }
        }

            return max;
        }
        
    
    private boolean isvowel(char ch){
        return ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u';
    }
}