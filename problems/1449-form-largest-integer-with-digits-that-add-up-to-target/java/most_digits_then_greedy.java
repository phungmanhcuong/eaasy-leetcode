class Solution {
    public String largestNumber(int[] cost, int target) {
        int[] most = new int[target + 1]; // most[t]: most digits with total cost exactly t (-1: impossible)
        Arrays.fill(most, -1);
        most[0] = 0;
        for (int t = 1; t <= target; t++) {
            for (int d = 0; d < 9; d++) {
                if (cost[d] <= t && most[t - cost[d]] >= 0) {
                    most[t] = Math.max(most[t], most[t - cost[d]] + 1);
                }
            }
        }
        if (most[target] < 0) {
            return "0";
        }
        StringBuilder sb = new StringBuilder();
        int t = target;
        while (t > 0) {
            for (int d = 8; d >= 0; d--) { // the largest digit that still allows the most digits
                if (cost[d] <= t && most[t - cost[d]] == most[t] - 1) {
                    sb.append((char) ('1' + d));
                    t -= cost[d];
                    break;
                }
            }
        }
        return sb.toString();
    }
}
