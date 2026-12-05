class Solution {
    public int stoneGameVI(int[] aliceValues, int[] bobValues) {
        int n = aliceValues.length;
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        // a stone is worth its value to you plus what it would have been worth to the other player
        Arrays.sort(order, (x, y) -> (aliceValues[y] + bobValues[y]) - (aliceValues[x] + bobValues[x]));
        int diff = 0; // Alice's points minus Bob's
        for (int turn = 0; turn < n; turn++) {
            int i = order[turn];
            diff += turn % 2 == 0 ? aliceValues[i] : -bobValues[i];
        }
        return Integer.compare(diff, 0);
    }
}
