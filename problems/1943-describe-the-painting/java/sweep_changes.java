class Solution {
    public List<List<Long>> splitPainting(int[][] segments) {
        TreeMap<Integer, Long> change = new TreeMap<>(); // point -> change in the colour sum there
        for (int[] s : segments) {
            change.merge(s[0], (long) s[2], Long::sum);
            change.merge(s[1], (long) -s[2], Long::sum);
        }
        List<List<Long>> res = new ArrayList<>();
        long sum = 0;
        Integer prev = null;
        for (Map.Entry<Integer, Long> e : change.entrySet()) {
            // every start or end is a boundary, even when the sum does not change there (the mix changes)
            if (prev != null && sum > 0) {
                res.add(List.of((long) prev, (long) e.getKey(), sum));
            }
            sum += e.getValue();
            prev = e.getKey();
        }
        return res;
    }
}
