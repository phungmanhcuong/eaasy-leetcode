class Solution {
    public int[] sortArrayByParityII(int[] nums) {
        int[] res = new int[nums.length];
        int even = 0; // next even index to fill
        int odd = 1; // next odd index to fill
        for (int x : nums) {
            if (x % 2 == 0) {
                res[even] = x;
                even += 2;
            } else {
                res[odd] = x;
                odd += 2;
            }
        }
        return res;
    }
}
