class Solution {
    public int minAreaRect(int[][] points) {
        TreeMap<Integer, List<Integer>> columns = new TreeMap<>(); // x -> the y values in that column
        for (int[] p : points) {
            columns.computeIfAbsent(p[0], k -> new ArrayList<>()).add(p[1]);
        }
        Map<Long, Integer> lastColumn = new HashMap<>(); // (y1, y2) -> the latest x whose column has both
        long best = Long.MAX_VALUE;
        for (Map.Entry<Integer, List<Integer>> e : columns.entrySet()) {
            int x = e.getKey();
            List<Integer> ys = e.getValue();
            Collections.sort(ys);
            for (int i = 0; i < ys.size(); i++) {
                for (int j = i + 1; j < ys.size(); j++) {
                    long pair = ys.get(i) * 40001L + ys.get(j);
                    Integer prev = lastColumn.get(pair);
                    if (prev != null) { // the nearest earlier column gives the narrowest rectangle for this pair
                        best = Math.min(best, (long) (x - prev) * (ys.get(j) - ys.get(i)));
                    }
                    lastColumn.put(pair, x);
                }
            }
        }
        return best == Long.MAX_VALUE ? 0 : (int) best;
    }
}
