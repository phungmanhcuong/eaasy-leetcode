class Solution {
    public int minSwaps(int[] nums, int[] forbidden) {
        int n = nums.length;
        Map<Integer, Integer> inNums = new HashMap<>();
        Map<Integer, Integer> inForbidden = new HashMap<>();
        Map<Integer, Integer> badByValue = new HashMap<>(); // bad spots grouped by their value
        int bad = 0;
        for (int i = 0; i < n; i++) {
            inNums.merge(nums[i], 1, Integer::sum);
            inForbidden.merge(forbidden[i], 1, Integer::sum);
            if (nums[i] == forbidden[i]) {
                bad++;
                badByValue.merge(nums[i], 1, Integer::sum);
            }
        }
        for (Map.Entry<Integer, Integer> e : inNums.entrySet()) {
            if (e.getValue() > n - inForbidden.getOrDefault(e.getKey(), 0)) {
                return -1; // not enough allowed spots for this value
            }
        }
        int biggest = 0;
        for (int c : badByValue.values()) {
            biggest = Math.max(biggest, c);
        }
        return Math.max((bad + 1) / 2, biggest); // a swap fixes two bad spots unless they share a value
    }
}
