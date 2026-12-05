class Solution {
    public int minOrAfterOperations(int[] nums, int k) {
        int answer = 0;
        int mask = 0; // bits we are trying to make 0 in the result
        for (int b = 29; b >= 0; b--) {
            mask |= 1 << b;
            int merges = 0;
            int cur = -1; // AND of the current group, on the masked bits
            for (int x : nums) {
                cur &= x & mask;
                if (cur != 0) {
                    merges++; // this number must be merged into the group
                } else {
                    cur = -1; // the group reached 0: start a new one
                }
            }
            if (merges > k) {
                answer |= 1 << b; // too expensive: this bit stays 1
                mask ^= 1 << b; // and stops being a goal
            }
        }
        return answer;
    }
}
