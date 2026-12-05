class Solution {
    public boolean canChoose(int[][] groups, int[] nums) {
        int pos = 0; // where the search for the next group starts
        for (int[] g : groups) {
            boolean found = false;
            while (!found && pos + g.length <= nums.length) {
                boolean match = true;
                for (int i = 0; i < g.length && match; i++) {
                    match = nums[pos + i] == g[i];
                }
                if (match) {
                    pos += g.length; // the next group must start after this one
                    found = true;
                } else {
                    pos++;
                }
            }
            if (!found) {
                return false;
            }
        }
        return true;
    }
}
