class Solution {
    public int maxStudents(char[][] seats) {
        int m = seats.length;
        int n = seats[0].length;
        int full = 1 << n;
        int[] best = new int[full]; // best[mask]: most students so far when the last row is seated as mask
        Arrays.fill(best, -1);
        best[0] = 0; // an empty "row above" the first row
        for (int r = 0; r < m; r++) {
            int good = 0; // seats that are not broken
            for (int c = 0; c < n; c++) {
                if (seats[r][c] == '.') {
                    good |= 1 << c;
                }
            }
            int[] next = new int[full];
            Arrays.fill(next, -1);
            for (int mask = 0; mask < full; mask++) {
                if ((mask & ~good) != 0 || (mask & (mask << 1)) != 0) {
                    continue; // uses a broken seat, or two students side by side
                }
                for (int above = 0; above < full; above++) {
                    if (best[above] < 0) {
                        continue;
                    }
                    if ((mask & (above << 1)) != 0 || (mask & (above >> 1)) != 0) {
                        continue; // a student could copy from the row above, diagonally
                    }
                    next[mask] = Math.max(next[mask], best[above] + Integer.bitCount(mask));
                }
            }
            best = next;
        }
        int answer = 0;
        for (int v : best) {
            answer = Math.max(answer, v);
        }
        return answer;
    }
}
