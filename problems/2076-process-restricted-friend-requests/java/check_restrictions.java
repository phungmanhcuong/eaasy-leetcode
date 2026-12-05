class Solution {
    private int[] parent;

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        boolean[] res = new boolean[requests.length];
        for (int q = 0; q < requests.length; q++) {
            int a = find(requests[q][0]);
            int b = find(requests[q][1]);
            boolean ok = true;
            if (a != b) {
                for (int[] r : restrictions) {
                    int x = find(r[0]);
                    int y = find(r[1]);
                    if ((x == a && y == b) || (x == b && y == a)) {
                        ok = false; // merging would make a forbidden pair friends
                        break;
                    }
                }
                if (ok) {
                    parent[a] = b;
                }
            }
            res[q] = ok;
        }
        return res;
    }

    private int find(int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
}
