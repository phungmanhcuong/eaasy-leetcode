class Solution {
    public int longestAwesome(String s) {
        int[] first = new int[1024]; // first[mask]: the earliest prefix length with this parity pattern
        Arrays.fill(first, Integer.MAX_VALUE);
        first[0] = 0; // the empty prefix
        int mask = 0;
        int best = 0;
        for (int i = 1; i <= s.length(); i++) {
            mask ^= 1 << (s.charAt(i - 1) - '0'); // flip this digit's parity
            if (first[mask] != Integer.MAX_VALUE) {
                best = Math.max(best, i - first[mask]); // every digit even in between
            }
            for (int d = 0; d < 10; d++) { // or exactly one digit odd (it goes in the middle)
                int other = mask ^ (1 << d);
                if (first[other] != Integer.MAX_VALUE) {
                    best = Math.max(best, i - first[other]);
                }
            }
            first[mask] = Math.min(first[mask], i);
        }
        return best;
    }
}
