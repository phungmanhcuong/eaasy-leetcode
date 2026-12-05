class Solution {
    public int maxHeight(int[][] cuboids) {
        int n = cuboids.length;
        int[][] c = new int[n][];
        for (int i = 0; i < n; i++) {
            c[i] = cuboids[i].clone();
            Arrays.sort(c[i]); // the largest side becomes the height
        }
        Arrays.sort(c, (a, b) -> a[0] != b[0] ? a[0] - b[0] : a[1] != b[1] ? a[1] - b[1] : a[2] - b[2]);
        int[] best = new int[n]; // best[i]: tallest stack with cuboid i on the bottom of what is above
        int answer = 0;
        for (int i = 0; i < n; i++) {
            best[i] = c[i][2];
            for (int j = 0; j < i; j++) {
                if (c[j][0] <= c[i][0] && c[j][1] <= c[i][1] && c[j][2] <= c[i][2]) { // j fits on top of i
                    best[i] = Math.max(best[i], best[j] + c[i][2]);
                }
            }
            answer = Math.max(answer, best[i]);
        }
        return answer;
    }
}
