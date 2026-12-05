class Solution {
    public int maxCoins(int[] piles) {
        int[] p = piles.clone();
        Arrays.sort(p);
        int total = 0;
        // Bob gets the n/3 smallest piles; from the rest, you get every second pile (the second largest each round)
        for (int i = p.length / 3; i < p.length; i += 2) {
            total += p[i];
        }
        return total;
    }
}
