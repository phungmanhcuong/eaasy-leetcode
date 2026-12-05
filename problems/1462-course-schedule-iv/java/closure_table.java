class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        int n = numCourses;
        boolean[][] reach = new boolean[n][n]; // reach[a][b]: a must be taken before b
        for (int[] p : prerequisites) {
            reach[p[0]][p[1]] = true;
        }
        for (int mid = 0; mid < n; mid++) { // allow paths through course `mid`
            for (int a = 0; a < n; a++) {
                if (!reach[a][mid]) {
                    continue;
                }
                for (int b = 0; b < n; b++) {
                    if (reach[mid][b]) {
                        reach[a][b] = true; // a before mid, mid before b
                    }
                }
            }
        }
        List<Boolean> res = new ArrayList<>();
        for (int[] q : queries) {
            res.add(reach[q[0]][q[1]]);
        }
        return res;
    }
}
