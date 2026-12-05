class Solution {
    public int scoreDifference(int[] nums) {
        boolean firstActive = true;
        int diff = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] % 2 == 1) {
                firstActive = !firstActive; // odd score: swap
            }
            if (i % 6 == 5) {
                firstActive = !firstActive; // every 6th game: swap
            }
            diff += firstActive ? nums[i] : -nums[i];
        }
        return diff;
    }
}
