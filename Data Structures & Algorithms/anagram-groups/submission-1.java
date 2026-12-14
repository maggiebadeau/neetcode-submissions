
class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> anagramMapping = new HashMap<>();

        for (int i = 0; i < strs.length; i++) {
            int[] arr = new int[26];

            for (int j = 0; j < strs[i].length(); j++) {
                char currChar = strs[i].charAt(j);
                arr[currChar - 'a']++;
            }

            String key = Arrays.toString(arr);
            List<String> anagramsInMap = anagramMapping.get(key);

            if (anagramsInMap == null) {
                anagramMapping.put(key, new ArrayList<>(List.of(strs[i])));
            } else {
                anagramsInMap.add(strs[i]);
            }
        }

        return new ArrayList<>(anagramMapping.values());
    }
}
