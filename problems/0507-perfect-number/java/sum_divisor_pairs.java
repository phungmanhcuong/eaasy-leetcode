class Solution {
    public boolean checkPerfectNumber(int num) {
        if (num <= 1) {
            return false; // 1 has no positive divisor other than itself
        }
        int sum = 1; // 1 divides everything; its partner num is excluded
        for (int d = 2; (long) d * d <= num; d++) {
            if (num % d == 0) {
                sum += d;
                if (d != num / d) {
                    sum += num / d; // the partner divisor, unless d is the square root
                }
            }
        }
        return sum == num;
    }
}
