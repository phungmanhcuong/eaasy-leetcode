class Solution {
    public long minCost(int[] basket1, int[] basket2) {
        Map<Integer, Integer> diff = new HashMap<>(); // count in basket1 minus count in basket2
        int smallest = Integer.MAX_VALUE;
        for (int x : basket1) {
            diff.merge(x, 1, Integer::sum);
            smallest = Math.min(smallest, x);
        }
        for (int x : basket2) {
            diff.merge(x, -1, Integer::sum);
            smallest = Math.min(smallest, x);
        }
        List<Integer> extra = new ArrayList<>(); // copies that must move to the other basket
        for (Map.Entry<Integer, Integer> e : diff.entrySet()) {
            int d = e.getValue();
            if (d % 2 != 0) {
                return -1; // an odd total cannot be split evenly
            }
            for (int i = 0; i < Math.abs(d) / 2; i++) {
                extra.add(e.getKey());
            }
        }
        Collections.sort(extra);
        long cost = 0;
        for (int i = 0; i < extra.size() / 2; i++) { // the cheaper half pays for every swap
            cost += Math.min(extra.get(i), 2L * smallest); // direct swap, or two swaps via the cheapest fruit
        }
        return cost;
    }
}
