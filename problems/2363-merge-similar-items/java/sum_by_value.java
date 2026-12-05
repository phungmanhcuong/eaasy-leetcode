class Solution {
    public List<List<Integer>> mergeSimilarItems(int[][] items1, int[][] items2) {
        TreeMap<Integer, Integer> weight = new TreeMap<>(); // sorted by value
        for (int[] it : items1) {
            weight.merge(it[0], it[1], Integer::sum);
        }
        for (int[] it : items2) {
            weight.merge(it[0], it[1], Integer::sum);
        }
        List<List<Integer>> res = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : weight.entrySet()) {
            res.add(List.of(e.getKey(), e.getValue()));
        }
        return res;
    }
}
