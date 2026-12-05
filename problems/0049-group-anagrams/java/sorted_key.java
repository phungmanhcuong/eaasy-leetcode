class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> groups = new HashMap<>();
        for (String s : strs) {
            char[] letters = s.toCharArray();
            Arrays.sort(letters); // anagrams have the same letters, so the same sorted form
            groups.computeIfAbsent(new String(letters), k -> new ArrayList<>()).add(s);
        }
        return new ArrayList<>(groups.values());
    }
}
