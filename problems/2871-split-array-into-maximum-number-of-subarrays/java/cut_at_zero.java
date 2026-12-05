class Solution {
    public int maxSubarrays(int[] nums) {
        int pieces = 0;
        int run = -1; // AND of the current piece (-1 = all bits set = empty piece)
        for (int x : nums) {
            run &= x;
            if (run == 0) {
                pieces++; // this piece already scores 0: cut here
                run = -1;
            }
        }
        return Math.max(pieces, 1); // AND of everything > 0: the whole array is the only best split
    }
}
