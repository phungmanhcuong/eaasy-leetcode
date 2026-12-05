class Solution {
    public int findValidSplit(int[] nums) {
        int n = nums.length;
        Map<Integer, Integer> last = new HashMap<>(); // prime -> the last index where it appears
        List<List<Integer>> primesAt = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            List<Integer> ps = new ArrayList<>();
            int x = nums[i];
            for (int p = 2; (long) p * p <= x; p++) {
                if (x % p == 0) {
                    ps.add(p);
                    while (x % p == 0) {
                        x /= p;
                    }
                }
            }
            if (x > 1) {
                ps.add(x);
            }
            for (int p : ps) {
                last.put(p, i);
            }
            primesAt.add(ps);
        }
        int reach = 0; // the left part must reach at least here to hold every prime it has
        for (int i = 0; i < n - 1; i++) {
            for (int p : primesAt.get(i)) {
                reach = Math.max(reach, last.get(p));
            }
            if (reach == i) {
                return i; // no prime crosses this cut
            }
        }
        return -1;
    }
}
