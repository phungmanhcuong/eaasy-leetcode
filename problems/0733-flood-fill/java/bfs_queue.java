class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old = image[sr][sc];
        if (old == color) {
            return image;
        }
        int m = image.length;
        int n = image[0].length;
        Deque<int[]> queue = new ArrayDeque<>();
        queue.add(new int[] {sr, sc});
        image[sr][sc] = color;
        int[] dr = {1, -1, 0, 0};
        int[] dc = {0, 0, 1, -1};
        while (!queue.isEmpty()) {
            int[] cur = queue.poll();
            for (int k = 0; k < 4; k++) {
                int r = cur[0] + dr[k];
                int c = cur[1] + dc[k];
                if (r >= 0 && r < m && c >= 0 && c < n && image[r][c] == old) {
                    image[r][c] = color;
                    queue.add(new int[] {r, c});
                }
            }
        }
        return image;
    }
}
