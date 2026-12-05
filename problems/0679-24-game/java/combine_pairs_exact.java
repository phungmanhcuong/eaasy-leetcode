class Solution {
    public boolean judgePoint24(int[] cards) {
        List<long[]> nums = new ArrayList<>(); // each number as {numerator, denominator}
        for (int c : cards) {
            nums.add(new long[] {c, 1});
        }
        return solve(nums);
    }

    private boolean solve(List<long[]> nums) {
        int n = nums.size();
        if (n == 1) {
            return nums.get(0)[0] == 24 * nums.get(0)[1]; // p / q = 24 without dividing
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                long a = nums.get(i)[0];
                long b = nums.get(i)[1];
                long c = nums.get(j)[0];
                long d = nums.get(j)[1];
                List<long[]> results = new ArrayList<>();
                results.add(new long[] {a * d + c * b, b * d});
                results.add(new long[] {a * d - c * b, b * d});
                results.add(new long[] {c * b - a * d, b * d});
                results.add(new long[] {a * c, b * d});
                if (c != 0) {
                    results.add(new long[] {a * d, b * c}); // (a/b) / (c/d)
                }
                if (a != 0) {
                    results.add(new long[] {c * b, d * a});
                }
                List<long[]> rest = new ArrayList<>();
                for (int k = 0; k < n; k++) {
                    if (k != i && k != j) {
                        rest.add(nums.get(k));
                    }
                }
                for (long[] r : results) {
                    rest.add(r);
                    if (solve(rest)) {
                        return true;
                    }
                    rest.remove(rest.size() - 1);
                }
            }
        }
        return false;
    }
}
