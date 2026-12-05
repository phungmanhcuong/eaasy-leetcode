class Solution {
    public int digitFrequencyScore(int n) {
        int total = 0;
        for (; n > 0; n /= 10) {
            total += n % 10; // d * freq(d) summed over d is the digit sum
        }
        return total;
    }
}
