class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int m = s1.length();
        if (s2.length() < m) {
            return false;
        }
        int[] balance = new int[26]; // letters of the window minus letters of s1
        for (char c : s1.toCharArray()) {
            balance[c - 'a']--;
        }
        int unbalanced = 0;
        for (int b : balance) {
            if (b != 0) {
                unbalanced++;
            }
        }
        for (int right = 0; right < s2.length(); right++) {
            unbalanced += change(balance, s2.charAt(right) - 'a', 1); // a letter enters the window
            if (right >= m) {
                unbalanced += change(balance, s2.charAt(right - m) - 'a', -1); // a letter leaves
            }
            if (unbalanced == 0) {
                return true; // the window has exactly the letters of s1
            }
        }
        return false;
    }

    /** Applies the change and returns how the number of unbalanced letters moved (-1, 0 or +1). */
    private int change(int[] balance, int letter, int delta) {
        int before = balance[letter] == 0 ? 0 : 1;
        balance[letter] += delta;
        int after = balance[letter] == 0 ? 0 : 1;
        return after - before;
    }
}
