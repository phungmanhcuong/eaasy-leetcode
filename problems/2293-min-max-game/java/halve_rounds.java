class Solution {
    public int minMaxGame(int[] nums) {
        int[] a = nums;
        while (a.length > 1) {
            int[] next = new int[a.length / 2];
            for (int i = 0; i < next.length; i++) {
                next[i] = i % 2 == 0 ? Math.min(a[2 * i], a[2 * i + 1]) : Math.max(a[2 * i], a[2 * i + 1]);
            }
            a = next; // half as long each round
        }
        return a[0];
    }
}
