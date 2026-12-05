class Solution {
    public int[] prisonAfterNDays(int[] cells, int n) {
        Map<Integer, Integer> seenAt = new HashMap<>(); // state (as a bit mask) -> days left when it was seen
        int state = 0;
        for (int c : cells) {
            state = state << 1 | c;
        }
        while (n > 0) {
            Integer before = seenAt.get(state);
            if (before != null) {
                n %= before - n; // the states repeat with this period: skip all complete cycles
                if (n == 0) {
                    break;
                }
            }
            seenAt.put(state, n);
            state = step(state);
            n--;
        }
        int[] res = new int[8];
        for (int i = 0; i < 8; i++) {
            res[i] = state >> (7 - i) & 1;
        }
        return res;
    }

    /** A cell is occupied tomorrow iff its two neighbours are equal today; the two end cells become empty. */
    private int step(int state) {
        return ~((state << 1) ^ (state >> 1)) & 0b01111110;
    }
}
