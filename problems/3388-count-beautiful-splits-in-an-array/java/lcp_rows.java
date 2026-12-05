class Solution {
    public int beautifulSplits(int[] nums) {
        int n = nums.length;
        int[] z = new int[n]; // z[i]: common prefix length of nums and nums[i:]
        for (int i = 1, l = 0, r = 0; i < n; i++) {
            if (i < r) {
                z[i] = Math.min(r - i, z[i - l]);
            }
            while (i + z[i] < n && nums[z[i]] == nums[i + z[i]]) {
                z[i]++;
            }
            if (i + z[i] > r) {
                l = i;
                r = i + z[i];
            }
        }
        int count = 0;
        int[] below = new int[n + 1]; // the row for i + 1: common prefix of nums[i+1:] and nums[j:]
        for (int i = n - 1; i >= 1; i--) {
            int[] row = new int[n + 1]; // row[j]: common prefix of nums[i:] and nums[j:]
            for (int j = n - 1; j > i; j--) {
                row[j] = nums[i] == nums[j] ? below[j + 1] + 1 : 0;
            }
            for (int j = i + 1; j < n; j++) { // nums1 = [0, i), nums2 = [i, j), nums3 = [j, n)
                boolean first = i <= j - i && z[i] >= i; // nums1 is a prefix of nums2
                boolean second = j - i <= n - j && row[j] >= j - i; // nums2 is a prefix of nums3
                if (first || second) {
                    count++;
                }
            }
            below = row;
        }
        return count;
    }
}
