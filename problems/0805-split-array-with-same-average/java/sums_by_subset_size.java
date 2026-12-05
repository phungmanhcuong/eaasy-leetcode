class Solution {
    public boolean splitArraySameAverage(int[] nums) {
        int n = nums.length;
        int total = 0;
        for (int x : nums) {
            total += x;
        }
        int half = n / 2; // one of the two parts has at most n / 2 elements
        boolean anySizeFits = false;
        for (int k = 1; k <= half; k++) {
            if (total * k % n == 0) {
                anySizeFits = true; // a part of k elements would need the integer sum total * k / n
            }
        }
        if (!anySizeFits) {
            return false;
        }
        List<Set<Integer>> sums = new ArrayList<>(); // sums.get(k): sums reachable with exactly k elements
        for (int k = 0; k <= half; k++) {
            sums.add(new HashSet<>());
        }
        sums.get(0).add(0);
        for (int x : nums) {
            for (int k = half; k >= 1; k--) { // downwards: each element is used once
                for (int s : sums.get(k - 1)) {
                    sums.get(k).add(s + x);
                }
            }
        }
        for (int k = 1; k <= half; k++) {
            if (total * k % n == 0 && sums.get(k).contains(total * k / n)) {
                return true;
            }
        }
        return false;
    }
}
