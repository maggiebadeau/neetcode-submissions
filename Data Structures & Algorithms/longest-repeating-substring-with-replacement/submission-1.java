class Solution {
    public int characterReplacement(String s, int k) {
        int left = 0;
        int longestRepeatingSubstring = 0;
        Map<Character, Integer> frequencyMap = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char incoming = s.charAt(right);
            frequencyMap.put(incoming, frequencyMap.getOrDefault(incoming, 0) + 1);

            while (right - left + 1 - Collections.max(frequencyMap.values()) > k) {

                char outgoing = s.charAt(left);
                frequencyMap.put(outgoing, frequencyMap.get(outgoing) - 1);

                left++;
            }

            longestRepeatingSubstring = Math.max(longestRepeatingSubstring, right - left + 1);
        }

        return longestRepeatingSubstring;
    }
}