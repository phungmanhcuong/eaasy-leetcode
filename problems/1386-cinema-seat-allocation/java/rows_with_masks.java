class Solution {
    public int maxNumberOfFamilies(int n, int[][] reservedSeats) {
        Map<Integer, Integer> taken = new HashMap<>(); // row -> bitmask of reserved seats
        for (int[] r : reservedSeats) {
            taken.merge(r[0], 1 << r[1], (a, b) -> a | b);
        }
        int left = 0b0000111100;   // seats 2..5
        int right = 0b1111000000;  // seats 6..9
        int middle = 0b0011110000; // seats 4..7
        int families = 2 * (n - taken.size()); // a row with no reservation fits two families
        for (int mask : taken.values()) {
            boolean l = (mask & left) == 0;
            boolean r = (mask & right) == 0;
            if (l && r) {
                families += 2;
            } else if (l || r || (mask & middle) == 0) {
                families += 1;
            }
        }
        return families;
    }
}
