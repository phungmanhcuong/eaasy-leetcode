class Solution {
    public boolean canConstruct(String s, int k) {
        if (k > s.length()) {
            return false; // every palindrome needs at least one letter
        }
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        int odd = 0;
        for (int c : count) {
            odd += c % 2;
        }
        return odd <= k; // each palindrome can hold at most one letter with an odd count, in its middle
    }
}
