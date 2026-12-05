class Solution {
    public int countSuffix(int[] nums, int[] target) {
        int n = nums.length;
        boolean[] prefixEqual = new boolean[n + 1]; // nums[0 .. i - 1] equals target[0 .. i - 1]
        prefixEqual[0] = true;
        for (int i = 0; i < n; i++) {
            prefixEqual[i + 1] = prefixEqual[i] && nums[i] == target[i];
        }
        int[] diff = new int[100_001]; // count in nums[i ..] minus count in target[i ..]
        int unequal = 0; // values whose counts differ
        boolean nonIncreasing = true; // target[i ..] is non-increasing
        int count = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (i + 1 < n && target[i] < target[i + 1]) {
                nonIncreasing = false;
            }
            unequal += change(diff, nums[i], 1);
            unequal += change(diff, target[i], -1);
            if (prefixEqual[i] && nonIncreasing && unequal == 0) {
                count++;
            }
        }
        return count;
    }

    private int change(int[] diff, int v, int d) { // returns the change in the number of unequal values
        boolean before = diff[v] != 0;
        diff[v] += d;
        boolean after = diff[v] != 0;
        return (after ? 1 : 0) - (before ? 1 : 0);
    }
}
