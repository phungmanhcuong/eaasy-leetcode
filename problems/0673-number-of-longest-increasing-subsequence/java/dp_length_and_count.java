class Solution {
    public int findNumberOfLIS(int[] nums) {
        int n = nums.length;
        int[] length = new int[n]; // longest increasing subsequence ending at i
        int[] count = new int[n]; // how many subsequences of that length end at i
        int best = 0;
        int total = 0;
        for (int i = 0; i < n; i++) {
            length[i] = 1;
            count[i] = 1;
            for (int j = 0; j < i; j++) {
                if (nums[j] >= nums[i]) {
                    continue;
                }
                if (length[j] + 1 > length[i]) {
                    length[i] = length[j] + 1; // a longer one: its ways replace the old ones
                    count[i] = count[j];
                } else if (length[j] + 1 == length[i]) {
                    count[i] += count[j]; // equally long: the ways add up
                }
            }
            if (length[i] > best) {
                best = length[i];
                total = count[i];
            } else if (length[i] == best) {
                total += count[i];
            }
        }
        return total;
    }
}
