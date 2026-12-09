class Solution {
    public String minWindow(String s, String t) {
        if(s==null || t==null || s.length()<t.length()){
            return "";
        }
        int[] freq = new int[128];
        for (char c : t.toCharArray()) {
            freq[c]++;
        }

        int left = 0, right = 0;
        int required = t.length(); 
        int minLen = Integer.MAX_VALUE;
        int startIndex = 0;

        while (right < s.length()) {
            char rChar = s.charAt(right);
            
           
            if (freq[rChar] > 0) {
                required--;
            }
            freq[rChar]--;
            right++;

            while (required == 0) {
                if (right - left < minLen) {
                    minLen = right - left;
                    startIndex = left;
                }

                char lChar = s.charAt(left);
                freq[lChar]++;
                
                
                if (freq[lChar] > 0) {
                    required++;
                }
                left++;
            }
        }
        return minLen==Integer.MAX_VALUE ?"":s.substring(startIndex,startIndex+minLen);
    }
}