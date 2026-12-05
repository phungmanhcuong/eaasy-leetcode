class Solution {
    public int minElements(int[] nums, int limit, int goal) {
        long sum = 0;
        for (int x : nums) {
            sum += x;
        }
        long gap = Math.abs(goal - sum);
        return (int) ((gap + limit - 1) / limit); // each new number covers at most `limit`
    }
}
