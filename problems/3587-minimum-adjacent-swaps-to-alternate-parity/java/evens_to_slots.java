class Solution {
    public int minSwaps(int[] nums) {
        int n = nums.length;
        List<Integer> evens = new ArrayList<>(); // where the even numbers are now
        for (int i = 0; i < n; i++) {
            if (nums[i] % 2 == 0) {
                evens.add(i);
            }
        }
        int e = evens.size();
        int o = n - e;
        if (Math.abs(e - o) > 1) {
            return -1; // cannot alternate
        }
        long best = Long.MAX_VALUE;
        for (int start = 0; start < 2; start++) { // even numbers on spots start, start + 2, ...
            int slots = (n - start + 1) / 2;
            if (slots != e) {
                continue; // this pattern needs a different count
            }
            long cost = 0;
            for (int k = 0; k < e; k++) {
                cost += Math.abs(evens.get(k) - (start + 2 * k)); // k-th even to k-th slot
            }
            best = Math.min(best, cost);
        }
        return (int) best;
    }
}
