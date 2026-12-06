import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/** Steps from the nearest start to every open cell ('.'); -1 if unreachable. Walls are '#'. */
final class Bfs {
    static int[][] gridDistances(char[][] grid, int[][] starts) {
        int rows = grid.length;
        int cols = grid[0].length;
        int[][] dist = new int[rows][cols];
        for (int[] row : dist) {
            Arrays.fill(row, -1);
        }
        Deque<int[]> q = new ArrayDeque<>();
        for (int[] s : starts) {
            dist[s[0]][s[1]] = 0;
            q.add(s);
        }
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
        while (!q.isEmpty()) {
            int[] cur = q.poll(); // cells leave the queue in order of distance
            for (int[] d : dirs) {
                int nr = cur[0] + d[0];
                int nc = cur[1] + d[1];
                if (nr >= 0 && nr < rows && nc >= 0 && nc < cols && grid[nr][nc] != '#' && dist[nr][nc] < 0) {
                    dist[nr][nc] = dist[cur[0]][cur[1]] + 1;
                    q.add(new int[] {nr, nc});
                }
            }
        }
        return dist;
    }
}
