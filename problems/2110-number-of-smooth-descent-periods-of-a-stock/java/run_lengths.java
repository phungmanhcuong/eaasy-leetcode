class Solution {
    public long getDescentPeriods(int[] prices) {
        long total = 0;
        long run = 0;
        for (int i = 0; i < prices.length; i++) {
            run = i > 0 && prices[i] == prices[i - 1] - 1 ? run + 1 : 1;
            total += run; // smooth periods that end on day i
        }
        return total;
    }
}
