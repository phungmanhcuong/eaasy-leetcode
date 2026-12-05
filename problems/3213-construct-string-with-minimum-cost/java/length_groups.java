class Solution {
    public int minimumCost(String target, String[] words, int[] costs) {
        Map<Integer, Map<String, Integer>> byLength = new TreeMap<>(); // length -> word -> cheapest cost
        for (int i = 0; i < words.length; i++) {
            byLength.computeIfAbsent(words[i].length(), l -> new HashMap<>())
                    .merge(words[i], costs[i], Math::min);
        }
        int n = target.length();
        long[] best = new long[n + 1]; // best[i]: cheapest cost for target[0..i-1]
        Arrays.fill(best, Long.MAX_VALUE);
        best[0] = 0;
        for (int i = 0; i < n; i++) {
            if (best[i] == Long.MAX_VALUE) {
                continue;
            }
            for (Map.Entry<Integer, Map<String, Integer>> e : byLength.entrySet()) { // few different lengths
                int len = e.getKey();
                if (i + len > n) {
                    break;
                }
                Integer c = e.getValue().get(target.substring(i, i + len));
                if (c != null) {
                    best[i + len] = Math.min(best[i + len], best[i] + c);
                }
            }
        }
        return best[n] == Long.MAX_VALUE ? -1 : (int) best[n];
    }
}
