class Solution {
    public int maximumLength(String s) {
        Map<String, Integer> count = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < s.length() && s.charAt(j) == s.charAt(i); j++) { // one repeated letter
                count.merge(s.substring(i, j + 1), 1, Integer::sum);
            }
        }
        int best = -1;
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            if (e.getValue() >= 3) {
                best = Math.max(best, e.getKey().length());
            }
        }
        return best;
    }
}
