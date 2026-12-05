class Solution {
    public int findLucky(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : arr) {
            count.merge(x, 1, Integer::sum);
        }
        int best = -1;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            if (e.getKey().equals(e.getValue())) {
                best = Math.max(best, e.getKey()); // its count equals its value
            }
        }
        return best;
    }
}
