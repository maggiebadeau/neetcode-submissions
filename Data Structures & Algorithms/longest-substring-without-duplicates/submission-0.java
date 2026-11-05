class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> currChars = new HashSet<>();
        int longestValidWindow = 0;
        int left = 0;
        int right = 0;

        while (right < s.length()) {
            char currentChar = s.charAt(right);

            while (currChars.contains(currentChar)) {
                currChars.remove(s.charAt(left));
                left++;
            }

            currChars.add(currentChar);
            longestValidWindow = Math.max(right - left + 1, longestValidWindow);
            right++;
        }
        
        return longestValidWindow;
    }
}
