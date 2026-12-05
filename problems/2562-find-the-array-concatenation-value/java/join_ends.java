class Solution {
    public long findTheArrayConcVal(int[] nums) {
        long total = 0;
        int i = 0;
        int j = nums.length - 1;
        while (i < j) {
            long shift = 1;
            for (int v = nums[j]; v > 0; v /= 10) {
                shift *= 10; // room for the digits of nums[j]
            }
            total += nums[i] * shift + nums[j]; // "first" followed by "last"
            i++;
            j--;
        }
        if (i == j) {
            total += nums[i]; // the middle one is added alone
        }
        return total;
    }
}
