class Solution {
    public int largestValsFromLabels(int[] values, int[] labels, int numWanted, int useLimit) {
        int n = values.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> values[b] - values[a]); // most valuable first
        Map<Integer, Integer> used = new HashMap<>(); // label -> items taken with it
        int total = 0;
        int taken = 0;
        for (int i : order) {
            if (taken == numWanted) {
                break;
            }
            if (used.getOrDefault(labels[i], 0) < useLimit) {
                used.merge(labels[i], 1, Integer::sum);
                total += values[i];
                taken++;
            }
        }
        return total;
    }
}
