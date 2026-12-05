class Solution {
    public int countPermutations(int[] complexity) {
        final long mod = 1_000_000_007L;
        long ways = 1;
        for (int i = 1; i < complexity.length; i++) {
            if (complexity[i] <= complexity[0]) {
                return 0; // nothing can ever unlock this computer
            }
            ways = ways * i % mod; // (n - 1)!
        }
        return (int) ways;
    }
}
