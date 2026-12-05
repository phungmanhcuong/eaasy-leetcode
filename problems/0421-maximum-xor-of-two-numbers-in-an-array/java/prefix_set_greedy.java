class Solution {
    public int findMaximumXOR(int[] nums) {
        int best = 0;
        int mask = 0;
        for (int bit = 30; bit >= 0; bit--) {
            mask |= 1 << bit; // look at the top bits down to `bit`
            Set<Integer> prefixes = new HashSet<>();
            for (int x : nums) {
                prefixes.add(x & mask);
            }
            int candidate = best | (1 << bit); // can this bit be 1 as well?
            for (int p : prefixes) {
                if (prefixes.contains(p ^ candidate)) { // p ^ q == candidate for some prefix q
                    best = candidate;
                    break;
                }
            }
        }
        return best;
    }
}
