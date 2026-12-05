class Solution {
    public boolean canAliceWin(int[] nums) {
        int single = 0;
        int dbl = 0;
        for (int x : nums) {
            if (x < 10) {
                single += x;
            } else {
                dbl += x;
            }
        }
        return single != dbl; // Alice picks whichever group is bigger
    }
}
