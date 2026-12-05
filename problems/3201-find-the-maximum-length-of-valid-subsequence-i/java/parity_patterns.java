class Solution {
    public int maximumLength(int[] nums) {
        int even = 0;
        int odd = 0;
        int alternating = 0;
        int last = -1; // parity of the last number taken into the alternating one
        for (int x : nums) {
            int p = x % 2;
            if (p == 0) {
                even++;
            } else {
                odd++;
            }
            if (p != last) { // take it whenever the parity switches
                alternating++;
                last = p;
            }
        }
        return Math.max(alternating, Math.max(even, odd));
    }
}
