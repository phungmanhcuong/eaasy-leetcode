class Solution {
    public int minCost(int n) {
        return n * (n - 1) / 2; // every pair of ones is separated exactly once
    }
}
