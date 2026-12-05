class Solution {
    public int minCostSetTime(int startAt, int moveCost, int pushCost, int targetSeconds) {
        int minutes = targetSeconds / 60;
        int seconds = targetSeconds % 60;
        int best = Math.min(cost(minutes, seconds, startAt, moveCost, pushCost),
            cost(minutes - 1, seconds + 60, startAt, moveCost, pushCost)); // e.g. 1:16 as 0:76
        return best;
    }

    private int cost(int minutes, int seconds, int start, int moveCost, int pushCost) {
        if (minutes < 0 || minutes > 99 || seconds > 99) {
            return Integer.MAX_VALUE; // cannot be typed in 4 digits
        }
        String digits = String.valueOf(minutes * 100 + seconds); // no leading zeros needed
        int total = 0;
        int finger = start;
        for (char c : digits.toCharArray()) {
            int d = c - '0';
            if (d != finger) {
                total += moveCost;
                finger = d;
            }
            total += pushCost;
        }
        return total;
    }
}
