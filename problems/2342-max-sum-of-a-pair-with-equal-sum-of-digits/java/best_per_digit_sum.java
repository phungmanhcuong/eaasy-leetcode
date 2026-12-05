class Solution {
    public int maximumSum(int[] nums) {
        int[] best = new int[82]; // digit sums are at most 9 * 9 = 81; 0 means "none yet"
        int answer = -1;
        for (int x : nums) {
            int s = 0;
            for (int v = x; v > 0; v /= 10) {
                s += v % 10;
            }
            if (best[s] > 0) {
                answer = Math.max(answer, best[s] + x); // pair with the largest earlier one in this group
            }
            best[s] = Math.max(best[s], x);
        }
        return answer;
    }
}
