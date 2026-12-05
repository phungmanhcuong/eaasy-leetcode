class Solution {
    public int[] deckRevealedIncreasing(int[] deck) {
        int n = deck.length;
        int[] sorted = deck.clone();
        Arrays.sort(sorted);
        Deque<Integer> positions = new ArrayDeque<>(); // positions of the deck, top first
        for (int i = 0; i < n; i++) {
            positions.add(i);
        }
        int[] res = new int[n];
        for (int card : sorted) {
            res[positions.poll()] = card; // this position is revealed next: it must hold the next smallest card
            if (!positions.isEmpty()) {
                positions.add(positions.poll()); // the following position goes to the bottom
            }
        }
        return res;
    }
}
