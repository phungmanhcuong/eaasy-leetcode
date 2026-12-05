class Solution {
    public int minOperations(int[] nums, int[] locked, int k) {
        int n = nums.length;
        int bad = 0; // locked indices that must be unlocked
        int maxSoFar = 0; // largest value in nums[0 .. i - 1]
        for (int i = 0; i < n; i++) {
            boolean stays = nums[i] == i + 1 && maxSoFar == i; // in place, and the values before it are exactly 1 .. i
            if (locked[i] == 1 && !stays) {
                bad++;
            }
            maxSoFar = Math.max(maxSoFar, nums[i]);
        }
        if (bad > k) {
            return -1;
        }
        long inversions = 0; // neighbour swaps needed to sort
        int[] tree = new int[n + 1];
        for (int i = n - 1; i >= 0; i--) {
            for (int p = nums[i] - 1; p > 0; p -= p & -p) {
                inversions += tree[p]; // smaller values to its right
            }
            for (int p = nums[i]; p <= n; p += p & -p) {
                tree[p]++;
            }
        }
        return (int) (inversions + bad);
    }
}
