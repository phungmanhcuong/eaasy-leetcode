class Solution {
    public int sumFourDivisors(int[] nums) {
        int total = 0;
        for (int x : nums) {
            int count = 0;
            int sum = 0;
            for (int d = 1; (long) d * d <= x && count <= 4; d++) {
                if (x % d == 0) {
                    int other = x / d;
                    count += d == other ? 1 : 2; // d and x / d come as a pair
                    sum += d == other ? d : d + other;
                }
            }
            if (count == 4) {
                total += sum;
            }
        }
        return total;
    }
}
