class Solution {
    public void sortColors(int[] nums) {
        int[] count = new int[3];
        for (int x : nums) {
            count[x]++;
        }
        int i = 0;
        for (int color = 0; color < 3; color++) {
            for (int k = 0; k < count[color]; k++) {
                nums[i++] = color;
            }
        }
    }
}
