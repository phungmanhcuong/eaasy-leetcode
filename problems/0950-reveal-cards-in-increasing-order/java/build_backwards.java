class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int[] sorted = deck.clone();
        Arrays.sort(sorted);
        Deque<Integer> pile = new ArrayDeque<>(); // the deck as it was just before each reveal, top first
        for (int i = sorted.length - 1; i >= 0; i--) {
            if (!pile.isEmpty()) {
                pile.addFirst(pile.pollLast()); // undo "move the top card to the bottom"
            }
            pile.addFirst(sorted[i]); // undo "reveal the top card"
        }
        int[] res = new int[sorted.length];
        int idx = 0;
        for (int card : pile) {
            res[idx++] = card;
        }
        return res;
    }
}
