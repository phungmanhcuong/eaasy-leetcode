class Solution {
    public int findMaxForm(String[] strs, int m, int n) {
        int[][] best = new int[m + 1][n + 1]; // best[z][o]: most strings using at most z zeros and o ones
        for (String s : strs) {
            int zeros = 0;
            for (char c : s.toCharArray()) {
                if (c == '0') {
                    zeros++;
                }
            }
            int ones = s.length() - zeros;
            for (int z = m; z >= zeros; z--) { // both capacities downwards: each string is used at most once
                for (int o = n; o >= ones; o--) {
                    best[z][o] = Math.max(best[z][o], best[z - zeros][o - ones] + 1);
                }
            }
        }
        return best[m][n];
    }
}
