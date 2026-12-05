class Solution {
    public boolean isPossibleToRearrange(String s, String t, int k) {
        int size = s.length() / k;
        Map<String, Integer> count = new HashMap<>();
        for (int i = 0; i < s.length(); i += size) {
            count.merge(s.substring(i, i + size), 1, Integer::sum); // blocks of s
            count.merge(t.substring(i, i + size), -1, Integer::sum); // blocks of t
        }
        for (int c : count.values()) {
            if (c != 0) {
                return false;
            }
        }
        return true;
    }
}
