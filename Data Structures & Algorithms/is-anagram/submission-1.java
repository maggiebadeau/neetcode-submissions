class Solution {
    public boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        Map<Character, Integer> frequencyMapS = new HashMap<>();
        Map<Character, Integer> frequencyMapT = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            Character currS = s.charAt(i);
            Character currT = t.charAt(i);

            frequencyMapS.put(currS, frequencyMapS.getOrDefault(currS, 0) + 1);
            frequencyMapT.put(currT, frequencyMapT.getOrDefault(currT, 0) + 1);
        }

        return frequencyMapS.equals(frequencyMapT);
    }
}
