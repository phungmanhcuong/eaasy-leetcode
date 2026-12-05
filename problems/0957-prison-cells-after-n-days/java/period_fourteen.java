class Solution {
    public int[] prisonAfterNDays(int[] cells, int n) {
        int[] cur = cells.clone();
        int days = (n - 1) % 14 + 1; // after the first day the states repeat every 14 days
        for (int d = 0; d < days; d++) {
            int[] next = new int[8];
            for (int i = 1; i < 7; i++) {
                next[i] = cur[i - 1] == cur[i + 1] ? 1 : 0;
            }
            cur = next;
        }
        return cur;
    }
}
