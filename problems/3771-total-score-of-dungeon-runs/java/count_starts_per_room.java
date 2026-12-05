class Solution {
    public long totalScore(int hp, int[] damage, int[] requirement) {
        int n = damage.length;
        long[] p = new long[n + 1]; // p[i]: damage of the first i rooms
        for (int i = 0; i < n; i++) {
            p[i + 1] = p[i] + damage[i];
        }
        long total = 0;
        for (int i = 0; i < n; i++) { // room i (0-based) scores for starts s <= i with p[s] >= need
            long need = p[i + 1] + requirement[i] - hp;
            int lo = 0;
            int hi = i + 1;
            while (lo < hi) { // first start s with p[s] >= need
                int mid = (lo + hi) / 2;
                if (p[mid] < need) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            total += i + 1 - lo; // starts lo .. i all score here
        }
        return total;
    }
}
