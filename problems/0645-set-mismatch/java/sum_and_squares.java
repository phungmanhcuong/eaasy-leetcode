class Solution {
    public int[] findErrorNums(int[] nums) {
        long n = nums.length;
        long diff = 0; // (sum of nums) - (1 + ... + n) = duplicate - missing
        long sqDiff = 0; // (sum of squares) - (1 + 4 + ... + n^2) = duplicate^2 - missing^2
        for (int i = 0; i < n; i++) {
            diff += nums[i] - (i + 1);
            sqDiff += (long) nums[i] * nums[i] - (long) (i + 1) * (i + 1);
        }
        long sum = sqDiff / diff; // duplicate + missing, because d^2 - m^2 = (d - m)(d + m)
        int duplicate = (int) ((sum + diff) / 2);
        int missing = (int) ((sum - diff) / 2);
        return new int[] {duplicate, missing};
    }
}
