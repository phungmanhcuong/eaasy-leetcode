class Solution {
    public int distributeCandies(int n, int limit) {
        int ways = 0;
        for (int a = 0; a <= Math.min(n, limit); a++) {
            for (int b = 0; b <= Math.min(n - a, limit); b++) {
                if (n - a - b <= limit) { // the third child gets the rest
                    ways++;
                }
            }
        }
        return ways;
    }
}
