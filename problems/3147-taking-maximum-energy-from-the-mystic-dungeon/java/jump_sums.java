class Solution {
    public int maximumEnergy(int[] energy, int k) {
        int n = energy.length;
        int[] gain = new int[n]; // energy collected when starting at i
        int best = Integer.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            gain[i] = energy[i] + (i + k < n ? gain[i + k] : 0);
            best = Math.max(best, gain[i]);
        }
        return best;
    }
}
