class Solution {
    public int numSub(String s) {
        long total = 0;
        int run = 0;
        for (char c : s.toCharArray()) {
            run = c == '1' ? run + 1 : 0;
            total += run; // substrings of ones that end here: lengths 1 .. run
        }
        return (int) (total % 1_000_000_007);
    }
}
