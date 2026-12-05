class Solution {
    private static final double EPS = 1e-6;

    public boolean judgePoint24(int[] cards) {
        List<Double> nums = new ArrayList<>();
        for (int c : cards) {
            nums.add((double) c);
        }
        return solve(nums);
    }

    private boolean solve(List<Double> nums) {
        int n = nums.size();
        if (n == 1) {
            return Math.abs(nums.get(0) - 24) < EPS;
        }
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) { // choose the two numbers combined next
                double a = nums.get(i);
                double b = nums.get(j);
                List<Double> results = new ArrayList<>(List.of(a + b, a - b, b - a, a * b));
                if (Math.abs(b) > EPS) {
                    results.add(a / b);
                }
                if (Math.abs(a) > EPS) {
                    results.add(b / a);
                }
                List<Double> rest = new ArrayList<>();
                for (int k = 0; k < n; k++) {
                    if (k != i && k != j) {
                        rest.add(nums.get(k));
                    }
                }
                for (double r : results) {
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
