class Solution {
    public int climbStairs(int n) {
        int prev = 1; // ways to stand on step i - 1 (start: the ground, one way)
        int cur = 1; // ways to stand on step i (start: step 1)
        for (int i = 2; i <= n; i++) {
            int next = prev + cur; // last move was a double step or a single step
            prev = cur;
            cur = next;
        }
        return cur;
    }
}
