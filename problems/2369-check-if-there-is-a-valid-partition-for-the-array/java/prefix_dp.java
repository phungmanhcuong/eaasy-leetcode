class Solution {
    public boolean validPartition(int[] nums) {
        int n = nums.length;
        boolean[] ok = new boolean[n + 1]; // ok[i]: nums[0..i-1] splits into valid pieces
        ok[0] = true;
        for (int i = 2; i <= n; i++) {
            int a = nums[i - 1];
            int b = nums[i - 2];
            if (a == b && ok[i - 2]) {
                ok[i] = true; // the last piece is two equal numbers
            }
            if (i >= 3 && ok[i - 3]) {
                int c = nums[i - 3];
                if ((a == b && b == c) || (b == c + 1 && a == b + 1)) {
                    ok[i] = true; // three equal, or three going up by 1
                }
            }
        }
        return ok[n];
    }
}
