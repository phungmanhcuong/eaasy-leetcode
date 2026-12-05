class Solution {
    private int[] sticks;
    private int side;

    public boolean makesquare(int[] matchsticks) {
        long total = 0;
        for (int x : matchsticks) {
            total += x;
        }
        if (matchsticks.length < 4 || total % 4 != 0) {
            return false;
        }
        side = (int) (total / 4);
        sticks = matchsticks.clone();
        Arrays.sort(sticks);
        for (int i = 0, j = sticks.length - 1; i < j; i++, j--) { // longest first: wrong branches die early
            int t = sticks[i];
            sticks[i] = sticks[j];
            sticks[j] = t;
        }
        if (sticks[0] > side) {
            return false;
        }
        return place(0, new int[4]);
    }

    private boolean place(int index, int[] sides) {
        if (index == sticks.length) {
            return true; // all sticks placed and no side overfull: every side is exactly full
        }
        for (int s = 0; s < 4; s++) {
            if (sides[s] + sticks[index] > side) {
                continue;
            }
            boolean sameAsEarlier = false; // sides with equal length are interchangeable: try only one of them
            for (int t = 0; t < s; t++) {
                if (sides[t] == sides[s]) {
                    sameAsEarlier = true;
                    break;
                }
            }
            if (sameAsEarlier) {
                continue;
            }
            sides[s] += sticks[index];
            if (place(index + 1, sides)) {
                return true;
            }
            sides[s] -= sticks[index];
        }
        return false;
    }
}
