class Solution {
    public int longestPalindrome(String s) {
        Set<Character> unpaired = new HashSet<>();
        int length = 0;
        for (char c : s.toCharArray()) {
            if (!unpaired.add(c)) { // the letter was waiting for a partner
                unpaired.remove(c);
                length += 2;
            }
        }
        return unpaired.isEmpty() ? length : length + 1;
    }
}
