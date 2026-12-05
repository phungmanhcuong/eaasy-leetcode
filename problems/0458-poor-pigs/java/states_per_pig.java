class Solution {
    public int poorPigs(int buckets, int minutesToDie, int minutesToTest) {
        int states = minutesToTest / minutesToDie + 1; // a pig dies in round 1, 2, ..., r, or survives
        int pigs = 0;
        long distinguishable = 1; // number of buckets that `pigs` pigs can tell apart
        while (distinguishable < buckets) {
            distinguishable *= states;
            pigs++;
        }
        return pigs;
    }
}
