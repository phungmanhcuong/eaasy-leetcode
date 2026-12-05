class Solution {
    public int maxCompatibilitySum(int[][] students, int[][] mentors) {
        int m = students.length;
        int[][] score = new int[m][m]; // score[s][t]: answers student s and mentor t share
        for (int s = 0; s < m; s++) {
            for (int t = 0; t < m; t++) {
                for (int q = 0; q < students[s].length; q++) {
                    if (students[s][q] == mentors[t][q]) {
                        score[s][t]++;
                    }
                }
            }
        }
        int[] best = new int[1 << m]; // best[used mentors]: highest total for the first bitCount students
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int used = 0; used < (1 << m); used++) {
            if (best[used] < 0) {
                continue;
            }
            int s = Integer.bitCount(used); // the next student
            if (s == m) {
                continue;
            }
            for (int t = 0; t < m; t++) {
                if ((used >> t & 1) == 0) {
                    int next = used | (1 << t);
                    best[next] = Math.max(best[next], best[used] + score[s][t]);
                }
            }
        }
        return best[(1 << m) - 1];
    }
}
