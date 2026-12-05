class Solution {
    public boolean escapeGhosts(int[][] ghosts, int[] target) {
        int mine = Math.abs(target[0]) + Math.abs(target[1]); // you start at the origin
        for (int[] g : ghosts) {
            int theirs = Math.abs(g[0] - target[0]) + Math.abs(g[1] - target[1]);
            if (theirs <= mine) {
                return false; // this ghost can be at the target no later than you
            }
        }
        return true;
    }
}
