class Solution {
    public int numDistinct(String s, String t) {
        int n = t.length();
        // ways[j]: number of ways to pick the first j letters of t from the part of s read so far
        long[] ways = new long[n + 1];
        ways[0] = 1; // the empty string can be picked in one way: pick nothing
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i); // read s without copying it
            for (int j = n; j >= 1; j--) { // right to left, so ways[j - 1] is still the value before c
                if (t.charAt(j - 1) == c) {
                    ways[j] += ways[j - 1]; // use c as the j-th letter of t
                }
            }
        }
        return (int) ways[n];
    }
}
