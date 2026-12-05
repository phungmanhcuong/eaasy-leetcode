class Solution {
    public int countHousePlacements(int n) {
        final long mod = 1_000_000_007;
        long empty = 1; // ways for one side where the last plot is empty
        long house = 1; // ways where the last plot has a house
        for (int i = 2; i <= n; i++) {
            long e = (empty + house) % mod; // an empty plot can follow anything
            long h = empty; // a house only after an empty plot
            empty = e;
            house = h;
        }
        long side = (empty + house) % mod;
        return (int) (side * side % mod); // the two sides are independent
    }
}
