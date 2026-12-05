class Solution {
    public int maxIncreasingGroups(List<Integer> usageLimits) {
        List<Integer> limits = new ArrayList<>(usageLimits);
        Collections.sort(limits);
        long total = 0; // uses available from the numbers seen so far
        long groups = 0;
        for (int limit : limits) {
            total += limit;
            if (total >= (groups + 1) * (groups + 2) / 2) {
                groups++; // enough uses for groups of sizes 1..groups+1
            }
        }
        return (int) groups;
    }
}
