class Solution {
    public int numWays(String s) {
        final long mod = 1_000_000_007;
        long n = s.length();
        List<Integer> ones = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones.add(i);
            }
        }
        int total = ones.size();
        if (total == 0) {
            return (int) ((n - 1) * (n - 2) / 2 % mod); // choose any 2 of the n - 1 gaps
        }
        if (total % 3 != 0) {
            return 0;
        }
        int t = total / 3;
        long firstCut = ones.get(t) - ones.get(t - 1); // gaps between the last one of part 1 and the first of part 2
        long secondCut = ones.get(2 * t) - ones.get(2 * t - 1);
        return (int) (firstCut * secondCut % mod);
    }
}
