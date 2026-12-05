class Solution {
    public int minimumIndex(int[] capacity, int itemSize) {
        int best = -1;
        for (int i = 0; i < capacity.length; i++) {
            if (capacity[i] >= itemSize && (best == -1 || capacity[i] < capacity[best])) {
                best = i; // fits, and strictly smaller (so ties keep the first)
            }
        }
        return best;
    }
}
