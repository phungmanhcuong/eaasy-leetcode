class Solution {
    public int maximumWidth(int[] planks) {
        Map<Long, Integer> count = new HashMap<>();
        for (int p : planks) {
            count.merge((long) p, 1, Integer::sum);
        }
        List<Long> values = new ArrayList<>(count.keySet());
        Map<Long, Long> pairs = new HashMap<>(); // height -> how many pairs can make it
        for (int a = 0; a < values.size(); a++) {
            long v = values.get(a);
            pairs.merge(2 * v, (long) (count.get(v) / 2), Long::sum); // two planks of the same height
            for (int b = a + 1; b < values.size(); b++) {
                long w = values.get(b);
                pairs.merge(v + w, (long) Math.min(count.get(v), count.get(w)), Long::sum);
            }
        }
        long best = 0;
        for (Map.Entry<Long, Integer> e : count.entrySet()) {
            best = Math.max(best, e.getValue() + pairs.getOrDefault(e.getKey(), 0L)); // singles plus pairs
        }
        for (Map.Entry<Long, Long> e : pairs.entrySet()) {
            best = Math.max(best, e.getValue() + count.getOrDefault(e.getKey(), 0));
        }
        return (int) best;
    }
}
