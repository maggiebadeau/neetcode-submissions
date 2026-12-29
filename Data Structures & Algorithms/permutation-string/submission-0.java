class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        Map<Character, Integer> freqMapS1 = computeFrequencyMap(s1);

        int left = 0;
        int right = s1.length() - 1;

        while (right < s2.length()) {
            Map<Character, Integer> freqMapSubstring = computeFrequencyMap(s2.substring(left, right + 1));

            if (freqMapSubstring.equals(freqMapS1)) {
                return true;
            }

            left++;
            right++;
        }

        return false;
    }

    protected Map<Character, Integer> computeFrequencyMap(String s) {
        Map<Character, Integer> freqMap = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            freqMap.put(s.charAt(i), freqMap.getOrDefault(s.charAt(i), 0) + 1);
        }

        return freqMap;
    }
}
