class Solution {
    public int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int old = image[sr][sc];
        if (old == color) {
            return image; // nothing changes, and recolouring could not mark cells as visited
        }
        int m = image.length;
        int n = image[0].length;
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[] {sr, sc});
        image[sr][sc] = color;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!stack.isEmpty()) {
            int[] cur = stack.pop();
            for (int[] d : dirs) {
                int r = cur[0] + d[0];
                int c = cur[1] + d[1];
                if (r >= 0 && r < m && c >= 0 && c < n && image[r][c] == old) {
                    image[r][c] = color; // recolour when pushing: the cell cannot be pushed again
                    stack.push(new int[] {r, c});
                }
            }
        }
        return image;
    }
}
