class Solution {
    public boolean scoreBalance(String s) {
        int total = 0;
        for (char c : s.toCharArray()) {
            total += c - 'a' + 1; // a = 1 ... z = 26
        }
        int left = 0;
        for (int i = 0; i + 1 < s.length(); i++) { // both parts non-empty
            left += s.charAt(i) - 'a' + 1;
            if (2 * left == total) {
                return true;
            }
        }
        return false;
    }
}
