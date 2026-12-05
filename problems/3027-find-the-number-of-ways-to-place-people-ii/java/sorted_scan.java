class Solution {
    public int numberOfPairs(int[][] points) {
        int[][] p = points.clone();
        Arrays.sort(p, (a, b) -> a[0] != b[0] ? Integer.compare(a[0], b[0]) : Integer.compare(b[1], a[1]));
        int n = p.length;
        int count = 0;
        for (int i = 0; i < n; i++) { // A = p[i]
            long highest = Long.MIN_VALUE; // highest y among accepted points so far
            for (int j = i + 1; j < n; j++) {
                int y = p[j][1];
                if (y <= p[i][1] && y > highest) { // not above A, and nothing seen blocks it
                    count++;
                    highest = y;
                }
            }
        }
        return count;
    }
}
