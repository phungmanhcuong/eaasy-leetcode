class Solution {
    public String majorityFrequencyGroup(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        Map<Integer, StringBuilder> groups = new HashMap<>(); // count -> letters with that count
        for (int c = 0; c < 26; c++) {
            if (count[c] > 0) {
                groups.computeIfAbsent(count[c], z -> new StringBuilder()).append((char) ('a' + c));
            }
        }
        int bestCount = 0;
        String best = "";
        for (Map.Entry<Integer, StringBuilder> e : groups.entrySet()) {
            int size = e.getValue().length();
            if (size > best.length() || (size == best.length() && e.getKey() > bestCount)) {
                best = e.getValue().toString(); // more letters, or the same size with a higher count
                bestCount = e.getKey();
            }
        }
        return best;
    }
}
