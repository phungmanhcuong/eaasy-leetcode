import java.util.ArrayList;
import java.util.List;

/** Lowest common ancestor by binary lifting: O(n log n) setup, O(log n) per query. parent[root] = -1. */
final class Lca {
    private final int[][] up; // up[j][v] = 2^j-th ancestor (the root points to itself)
    private final int[] depth;
    private final int log;

    Lca(int[] parent) {
        int n = parent.length;
        List<List<Integer>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        int root = 0;
        for (int v = 0; v < n; v++) {
            if (parent[v] < 0) {
                root = v;
            } else {
                children.get(parent[v]).add(v);
            }
        }
        depth = new int[n];
        int[] order = new int[n];
        int len = 0;
        order[len++] = root;
        for (int i = 0; i < len; i++) {
            for (int c : children.get(order[i])) {
                depth[c] = depth[order[i]] + 1;
                order[len++] = c;
            }
        }
        log = Math.max(1, 32 - Integer.numberOfLeadingZeros(n));
        up = new int[log][n];
        for (int v = 0; v < n; v++) {
            up[0][v] = parent[v] < 0 ? v : parent[v];
        }
        for (int j = 1; j < log; j++) {
            for (int v = 0; v < n; v++) {
                up[j][v] = up[j - 1][up[j - 1][v]];
            }
        }
    }

    int query(int a, int b) {
        if (depth[a] < depth[b]) {
            int t = a;
            a = b;
            b = t;
        }
        int diff = depth[a] - depth[b];
        for (int j = 0; j < log; j++) {
            if ((diff >> j & 1) == 1) {
                a = up[j][a]; // lift a to b's depth
            }
        }
        if (a == b) {
            return a;
        }
        for (int j = log - 1; j >= 0; j--) {
            if (up[j][a] != up[j][b]) {
                a = up[j][a]; // lift both while they stay apart
                b = up[j][b];
            }
        }
        return up[0][a];
    }
}
