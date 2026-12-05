class Solution {
    public int minimumLength(String s) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int left = 0;
        for (int c : count) {
            if (c > 0) {
                left += c % 2 == 1 ? 1 : 2; // remove pairs until 1 or 2 copies stay
            }
        }
        return left;
    }
}
