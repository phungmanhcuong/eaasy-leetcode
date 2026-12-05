class Solution {
    public long maxSubarrays(int n, int[][] conflictingPairs) {
        int p = conflictingPairs.length;
        List<List<Integer>> startingAt = new ArrayList<>(); // pairs listed by their smaller end a
        for (int i = 0; i <= n; i++) {
            startingAt.add(new ArrayList<>());
        }
        int[] high = new int[p];
        for (int i = 0; i < p; i++) {
            int a = Math.min(conflictingPairs[i][0], conflictingPairs[i][1]);
            high[i] = Math.max(conflictingPairs[i][0], conflictingPairs[i][1]);
            startingAt.get(a).add(i);
        }
        long[] gain = new long[p]; // extra subarrays if this pair is dropped
        int min1 = n + 1; // smallest b among pairs with a >= l
        int min2 = n + 1; // second smallest
        int who = -1; // the pair with the smallest b
        long base = 0;
        for (int l = n; l >= 1; l--) {
            for (int id : startingAt.get(l)) {
                int b = high[id];
                if (b < min1) {
                    min2 = min1;
                    min1 = b;
                    who = id;
                } else if (b < min2) {
                    min2 = b;
                }
            }
            base += min1 - l; // ends from l to min1 - 1 are fine
            if (who != -1) {
                gain[who] += min2 - min1; // without that pair, ends could reach min2 - 1
            }
        }
        long best = 0;
        for (long g : gain) {
            best = Math.max(best, g);
        }
        return base + best;
    }
}
