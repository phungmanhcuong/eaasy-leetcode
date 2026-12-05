class Solution {
    public long minimumRemoval(int[] beans) {
        int[] b = beans.clone();
        Arrays.sort(b);
        long total = 0;
        for (int x : b) {
            total += x;
        }
        long keep = 0;
        int n = b.length;
        for (int i = 0; i < n; i++) {
            keep = Math.max(keep, (long) b[i] * (n - i)); // bags i.. are cut to b[i]; smaller ones emptied
        }
        return total - keep;
    }
}
