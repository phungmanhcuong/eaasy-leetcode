class Solution {
    public long minimumReplacement(int[] nums) {
        long ops = 0;
        long limit = nums[nums.length - 1]; // everything to the left must end at or below this
        for (int i = nums.length - 2; i >= 0; i--) {
            long x = nums[i];
            if (x <= limit) {
                limit = x;
                continue;
            }
            long parts = (x + limit - 1) / limit; // the fewest parts that are all <= limit
            ops += parts - 1;
            limit = x / parts; // an even split makes the smallest part as large as possible
        }
        return ops;
    }
}
