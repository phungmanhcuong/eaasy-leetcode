class Solution {
    public String maxSumOfSquares(int num, int sum) {
        if (sum > 9 * num) {
            return ""; // too much for num digits
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < num; i++) {
            int d = Math.min(9, sum); // as many 9s as possible, biggest first
            sb.append((char) ('0' + d));
            sum -= d;
        }
        return sb.toString();
    }
}
