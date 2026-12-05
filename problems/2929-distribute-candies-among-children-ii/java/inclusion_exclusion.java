class Solution {
    public long distributeCandies(int n, int limit) {
        long over = limit + 1L; // giving a child more than limit = giving it limit + 1 first
        return ways(n) - 3 * ways(n - over) + 3 * ways(n - 2 * over) - ways(n - 3 * over);
    }

    /** Ways to split m candies among 3 children with no limit: C(m + 2, 2). */
    private long ways(long m) {
        return m < 0 ? 0 : (m + 2) * (m + 1) / 2;
    }
}
