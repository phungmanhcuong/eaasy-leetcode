class Solution {
    public int maxSumDivThree(int[] nums) {
        int total = 0;
        int[][] small = {{Integer.MAX_VALUE, Integer.MAX_VALUE}, {Integer.MAX_VALUE, Integer.MAX_VALUE}};
        // small[0]: the two smallest numbers with remainder 1; small[1]: the two smallest with remainder 2
        for (int x : nums) {
            total += x;
            int r = x % 3;
            if (r == 0) {
                continue;
            }
            int[] s = small[r - 1];
            if (x < s[0]) {
                s[1] = s[0];
                s[0] = x;
            } else if (x < s[1]) {
                s[1] = x;
            }
        }
        int r = total % 3;
        if (r == 0) {
            return total;
        }
        long one = small[r - 1][0]; // drop one number with the same remainder
        long two = (long) small[2 - r][0] + small[2 - r][1]; // or two numbers with the other remainder
        long drop = Math.min(one, two);
        return drop >= Integer.MAX_VALUE ? 0 : (int) (total - drop);
    }
}
