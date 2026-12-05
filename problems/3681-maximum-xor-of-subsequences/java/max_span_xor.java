class Solution {
    public int maxXorSubsequences(int[] nums) {
        int[] basis = new int[31];
        for (int x : nums) {
            int v = x;
            for (int bit = 30; bit >= 0 && v != 0; bit--) {
                if ((v >> bit & 1) == 0) {
                    continue;
                }
                if (basis[bit] == 0) {
                    basis[bit] = v; // a new independent direction
                    v = 0;
                } else {
                    v ^= basis[bit];
                }
            }
        }
        int best = 0;
        for (int bit = 30; bit >= 0; bit--) {
            if ((best ^ basis[bit]) > best) {
                best ^= basis[bit]; // turn on the highest bits we can
            }
        }
        return best;
    }
}
