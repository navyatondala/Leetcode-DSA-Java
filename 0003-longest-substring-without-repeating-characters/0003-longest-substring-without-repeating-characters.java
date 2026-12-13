class Solution {
    public int lengthOfLongestSubstring(String s) {
        
        HashMap<Character, Integer> map = new HashMap<>();
        int n = s.length();
        int l = 0;
        int maxlength = 0;
        for(int r=0; r<n; r++){
            char ch = s.charAt(r);

            if(map.containsKey(ch)){
                l = Math.max(l,map.get(ch)+1);
            }
            map.put(ch,r);
            maxlength = Math.max(maxlength,r-l+1);
        }
        return maxlength;
    }
}