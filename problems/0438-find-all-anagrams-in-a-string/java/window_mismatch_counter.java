class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        List<Integer> res = new ArrayList<>();
        int m = p.length();
        if (s.length() < m) {
            return res;
        }
        int[] balance = new int[26]; // letters of the window minus letters of p
        for (char c : p.toCharArray()) {
            balance[c - 'a']--;
        }
        int unbalanced = 0; // letters whose balance is not zero
        for (int b : balance) {
            if (b != 0) {
                unbalanced++;
            }
        }
        for (int right = 0; right < s.length(); right++) {
            unbalanced += change(balance, s.charAt(right) - 'a', 1); // a letter enters the window
            if (right >= m) {
                unbalanced += change(balance, s.charAt(right - m) - 'a', -1); // a letter leaves
            }
            if (right >= m - 1 && unbalanced == 0) {
                res.add(right - m + 1);
            }
        }
        return res;
    }

    /** Applies the change and returns how the number of unbalanced letters moved (-1, 0 or +1). */
    private int change(int[] balance, int letter, int delta) {
        int before = balance[letter] == 0 ? 0 : 1;
        balance[letter] += delta;
        int after = balance[letter] == 0 ? 0 : 1;
        return after - before;
    }
}
