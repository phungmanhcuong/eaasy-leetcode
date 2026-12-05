class Solution {
    public int minimumCardPickup(int[] cards) {
        Map<Integer, Integer> last = new HashMap<>(); // value -> its latest index
        int best = Integer.MAX_VALUE;
        for (int i = 0; i < cards.length; i++) {
            Integer j = last.put(cards[i], i);
            if (j != null) {
                best = Math.min(best, i - j + 1); // the closest earlier copy gives the shortest run
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
