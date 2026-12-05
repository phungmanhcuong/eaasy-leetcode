class Solution {
    public int numPairsDivisibleBy60(int[] time) {
        int[] seen = new int[60]; // seen[r]: earlier songs with duration % 60 == r
        int pairs = 0;
        for (int t : time) {
            int r = t % 60;
            pairs += seen[(60 - r) % 60]; // the partner must supply what is missing to 60; 0 pairs with 0
            seen[r]++;
        }
        return pairs;
    }
}
