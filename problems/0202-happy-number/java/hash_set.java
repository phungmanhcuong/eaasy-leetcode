class Solution {
    public boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();
        while (n != 1 && seen.add(n)) { // stop at 1, or when a number comes back
            n = next(n);
        }
        return n == 1;
    }

    private int next(int n) {
        int sum = 0;
        for (; n > 0; n /= 10) {
            int d = n % 10;
            sum += d * d;
        }
        return sum;
    }
}
