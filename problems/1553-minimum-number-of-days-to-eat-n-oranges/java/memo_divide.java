class Solution {
    private final Map<Integer, Integer> memo = new HashMap<>();

    public int minDays(int n) {
        if (n <= 1) {
            return n;
        }
        Integer cached = memo.get(n);
        if (cached != null) {
            return cached;
        }
        // eat one orange at a time until n is divisible, then do the big step
        int days = 1 + Math.min(n % 2 + minDays(n / 2), n % 3 + minDays(n / 3));
        memo.put(n, days);
        return days;
    }
}
