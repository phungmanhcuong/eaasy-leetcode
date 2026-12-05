class Solution {
    public int countSubarrays(int[] nums, int k) {
        int n = nums.length;
        int p = 0;
        while (nums[p] != k) {
            p++; // the subarray must contain k
        }
        Map<Integer, Integer> left = new HashMap<>(); // balance of nums[i..p-1] -> how many starts i
        int bal = 0;
        left.put(0, 1);
        for (int i = p - 1; i >= 0; i--) {
            bal += nums[i] > k ? 1 : -1;
            left.merge(bal, 1, Integer::sum);
        }
        int count = 0;
        bal = 0;
        for (int j = p; j < n; j++) {
            if (j > p) {
                bal += nums[j] > k ? 1 : -1;
            }
            // total balance 0 (odd length) or 1 (even length: k is the lower middle)
            count += left.getOrDefault(-bal, 0) + left.getOrDefault(1 - bal, 0);
        }
        return count;
    }
}
