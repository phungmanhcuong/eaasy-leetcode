class Solution {
    public int flipLights(int n, int presses) {
        int m = Math.min(n, 6); // the pattern of flips repeats every 6 bulbs
        int[] button = new int[4]; // bit i set: the button flips bulb i + 1
        for (int i = 0; i < m; i++) {
            button[0] |= 1 << i; // all bulbs
            if (i % 2 == 1) {
                button[1] |= 1 << i; // even-numbered bulbs 2, 4, 6
            } else {
                button[2] |= 1 << i; // odd-numbered bulbs 1, 3, 5
            }
            if (i % 3 == 0) {
                button[3] |= 1 << i; // bulbs 1, 4
            }
        }
        Set<Integer> states = new HashSet<>();
        for (int subset = 0; subset < 16; subset++) { // which buttons are pressed an odd number of times
            int used = Integer.bitCount(subset);
            if (used > presses || (presses - used) % 2 != 0) {
                continue; // the spare presses must cancel in pairs
            }
            int state = 0;
            for (int b = 0; b < 4; b++) {
                if ((subset >> b & 1) == 1) {
                    state ^= button[b];
                }
            }
            states.add(state);
        }
        return states.size();
    }
}
