class Solution {
    public double mincostToHireWorkers(int[] quality, int[] wage, int k) {
        int n = quality.length;
        double best = Double.MAX_VALUE;
        for (int cap = 0; cap < n; cap++) { // worker `cap` sets the pay rate
            List<Integer> eligible = new ArrayList<>(); // qualities of the workers satisfied by that rate
            for (int i = 0; i < n; i++) {
                if ((long) wage[i] * quality[cap] <= (long) wage[cap] * quality[i]) {
                    eligible.add(quality[i]);
                }
            }
            if (eligible.size() < k) {
                continue;
            }
            Collections.sort(eligible);
            long sum = 0;
            for (int j = 0; j < k; j++) {
                sum += eligible.get(j); // the k cheapest at this rate (the captain need not be among them:
            } // that group is then feasible at an even lower rate, found with another captain)
            best = Math.min(best, sum * (double) wage[cap] / quality[cap]);
        }
        return best;
    }
}
