class Solution {
    public List<List<Integer>> findWinners(int[][] matches) {
        TreeMap<Integer, Integer> losses = new TreeMap<>(); // sorted by player
        for (int[] m : matches) {
            losses.putIfAbsent(m[0], 0); // a winner has played, even with no losses
            losses.merge(m[1], 1, Integer::sum);
        }
        List<Integer> none = new ArrayList<>();
        List<Integer> one = new ArrayList<>();
        for (Map.Entry<Integer, Integer> e : losses.entrySet()) {
            if (e.getValue() == 0) {
                none.add(e.getKey());
            } else if (e.getValue() == 1) {
                one.add(e.getKey());
            }
        }
        return List.of(none, one);
    }
}
