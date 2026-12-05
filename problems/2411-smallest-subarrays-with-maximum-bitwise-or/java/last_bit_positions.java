class Solution {
    public int[] smallestSubarrays(int[] nums) {
        int n = nums.length;
        int[] nearest = new int[31]; // nearest index at or after i that has each bit (0 = none yet)
        Arrays.fill(nearest, -1);
        int[] res = new int[n];
        for (int i = n - 1; i >= 0; i--) {
            int reach = i; // the subarray has at least one number
            for (int b = 0; b < 31; b++) {
                if ((nums[i] >> b & 1) == 1) {
                    nearest[b] = i;
                }
                reach = Math.max(reach, nearest[b]); // must include every bit available from i on
            }
            res[i] = reach - i + 1;
        }
        return res;
    }
}
