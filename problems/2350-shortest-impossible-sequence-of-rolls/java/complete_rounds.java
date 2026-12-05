class Solution {
    public int shortestSequence(int[] rolls, int k) {
        Set<Integer> seen = new HashSet<>();
        int rounds = 0;
        for (int r : rolls) {
            seen.add(r);
            if (seen.size() == k) { // every value showed up: one more round is complete
                rounds++;
                seen.clear();
            }
        }
        return rounds + 1; // every sequence of length `rounds` exists; some of length rounds + 1 does not
    }
}
