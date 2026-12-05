class Solution {
    public int mostFrequentEven(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : nums) {
            if (x % 2 == 0) {
                count.merge(x, 1, Integer::sum);
            }
        }
        int best = -1;
        int most = 0;
        for (Map.Entry<Integer, Integer> e : count.entrySet()) {
            int c = e.getValue();
            if (c > most || (c == most && e.getKey() < best)) { // ties: the smaller number
                best = e.getKey();
                most = c;
            }
        }
        return best;
    }
}
