class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int[] p = potions.clone();
        Arrays.sort(p);
        int m = p.length;
        int[] res = new int[spells.length];
        for (int i = 0; i < spells.length; i++) {
            long need = (success + spells[i] - 1) / spells[i]; // the weakest potion that still works
            int lo = 0;
            int hi = m;
            while (lo < hi) { // the first potion >= need
                int mid = (lo + hi) / 2;
                if (p[mid] < need) {
                    lo = mid + 1;
                } else {
                    hi = mid;
                }
            }
            res[i] = m - lo;
        }
        return res;
    }
}
