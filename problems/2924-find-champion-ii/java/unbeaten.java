class Solution {
    public int findChampion(int n, int[][] edges) {
        boolean[] beaten = new boolean[n];
        for (int[] e : edges) {
            beaten[e[1]] = true; // e[0] is stronger than e[1]
        }
        int champion = -1;
        for (int i = 0; i < n; i++) {
            if (!beaten[i]) {
                if (champion != -1) {
                    return -1; // two unbeaten teams: no single champion
                }
                champion = i;
            }
        }
        return champion;
    }
}
