class Solution {
    public int unhappyFriends(int n, int[][] preferences, int[][] pairs) {
        int[][] rank = new int[n][n]; // rank[x][y]: position of y in x's list (smaller = liked more)
        for (int x = 0; x < n; x++) {
            for (int i = 0; i < n - 1; i++) {
                rank[x][preferences[x][i]] = i;
            }
        }
        int[] partner = new int[n];
        for (int[] p : pairs) {
            partner[p[0]] = p[1];
            partner[p[1]] = p[0];
        }
        int unhappy = 0;
        for (int x = 0; x < n; x++) {
            int y = partner[x];
            for (int i = 0; i < rank[x][y]; i++) { // everyone x likes more than y
                int u = preferences[x][i];
                if (rank[u][x] < rank[u][partner[u]]) {
                    unhappy++; // u also likes x more than u's own partner
                    break;
                }
            }
        }
        return unhappy;
    }
}
