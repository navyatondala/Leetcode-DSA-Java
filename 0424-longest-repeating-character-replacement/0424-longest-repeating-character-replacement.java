class Solution {
    public int characterReplacement(String s, int k) {
         int[] freq = new int[26];
         int n = s.length();
         int l=0, maxlen = 0, maxfreq=0;
         for(int r=0; r<n; r++){
            char ch = s.charAt(r);
            freq[ch - 'A']++;
            maxfreq = Math.max(maxfreq, freq[ch-'A']);
            int windowSize = r-l+1;
            if(windowSize - maxfreq > k){
                freq[s.charAt(l)-'A']--;
                l++;
            }
            maxlen = Math.max(maxlen,r-l+1);
         }
         return maxlen;
    }
}