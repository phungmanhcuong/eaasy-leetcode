class Solution {
    public int minimumRounds(int[] tasks) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int t : tasks) {
            count.merge(t, 1, Integer::sum);
        }
        int rounds = 0;
        for (int c : count.values()) {
            if (c == 1) {
                return -1; // a single task cannot be done in a round of 2 or 3
            }
            rounds += (c + 2) / 3; // as many 3s as possible; a leftover of 1 or 2 costs one more round
        }
        return rounds;
    }
}
