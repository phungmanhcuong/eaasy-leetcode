class Solution {
    public int findTargetSumWays(int[] nums, int target) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        // P = numbers with '+', N = numbers with '-':  P - N = target and P + N = sum  =>  P = (sum + target) / 2
        if (Math.abs(target) > sum || (sum + target) % 2 != 0) {
            return 0;
        }
        int want = (sum + target) / 2;
        int[] ways = new int[want + 1]; // ways[t]: number of subsets of the numbers seen so far with sum t
        ways[0] = 1;
        for (int x : nums) {
            for (int t = want; t >= x; t--) { // downwards: each number is used at most once
                ways[t] += ways[t - x];
            }
        }
        return ways[want];
    }
}
