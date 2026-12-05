class Solution {
    public int minimumRightShifts(List<Integer> nums) {
        int n = nums.size();
        int drop = -1; // index where the numbers go down
        for (int i = 1; i < n; i++) {
            if (nums.get(i) < nums.get(i - 1)) {
                if (drop != -1) {
                    return -1; // two drops: not a rotated sorted array
                }
                drop = i;
            }
        }
        if (drop == -1) {
            return 0; // already sorted
        }
        return nums.get(n - 1) < nums.get(0) ? n - drop : -1; // the end must fit before the start
    }
}
