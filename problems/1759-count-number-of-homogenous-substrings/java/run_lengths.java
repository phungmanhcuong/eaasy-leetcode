class Solution {
    public int countHomogenous(String s) {
        long total = 0;
        int run = 0;
        for (int i = 0; i < s.length(); i++) {
            run = i > 0 && s.charAt(i) == s.charAt(i - 1) ? run + 1 : 1;
            total += run; // one-letter substrings ending here: lengths 1 .. run
        }
        return (int) (total % 1_000_000_007);
    }
}
