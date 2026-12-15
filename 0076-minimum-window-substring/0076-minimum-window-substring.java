class Solution {
    public String minWindow(String s, String t) {

        if (s.length() < t.length()) {
            return "";
        }

        int[] freq = new int[128];

        // Store frequency of characters in t
        for (int i = 0; i < t.length(); i++) {
            freq[t.charAt(i)]++;
        }

        int left = 0;
        int start = 0;
        int minLength = Integer.MAX_VALUE;

        int required = t.length();

        for (int right = 0; right < s.length(); right++) {

            char ch = s.charAt(right);

            // Character is required
            if (freq[ch] > 0) {
                required--;
            }

            freq[ch]--;

            // Valid window: all characters are found
            while (required == 0) {

                // Update minimum window
                if (right - left + 1 < minLength) {
                    minLength = right - left + 1;
                    start = left;
                }

                char leftChar = s.charAt(left);

                freq[leftChar]++;

                // If character becomes necessary,
                // window is no longer valid
                if (freq[leftChar] > 0) {
                    required++;
                }

                left++;
            }
        }

        if (minLength == Integer.MAX_VALUE) {
            return "";
        }

        return s.substring(start, start + minLength);
    }
}

        
        
   