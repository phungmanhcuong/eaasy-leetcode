class Solution {
    public boolean isHappy(int n) {
        int slow = n;
        int fast = next(n);
        while (fast != 1 && slow != fast) {
            slow = next(slow); // one step
            fast = next(next(fast)); // two steps
        }
        return fast == 1;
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
