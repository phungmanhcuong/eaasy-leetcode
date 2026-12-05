class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> {
            int da = digitSum(nums[a]);
            int db = digitSum(nums[b]);
            return da != db ? Integer.compare(da, db) : Integer.compare(nums[a], nums[b]);
        });
        boolean[] seen = new boolean[n];
        int cycles = 0;
        for (int i = 0; i < n; i++) {
            if (!seen[i]) {
                cycles++;
                for (int j = i; !seen[j]; j = order[j]) { // follow where each spot's number comes from
                    seen[j] = true;
                }
            }
        }
        return n - cycles; // each cycle of length L needs L - 1 swaps
    }

    private int digitSum(int x) {
        int s = 0;
        for (; x > 0; x /= 10) {
            s += x % 10;
        }
        return s;
    }
}
