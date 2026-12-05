class Solution {
    public int mostFrequent(int[] nums, int key) {
        int[] count = new int[1001];
        int best = 0;
        for (int i = 0; i + 1 < nums.length; i++) {
            if (nums[i] == key) {
                int t = nums[i + 1]; // the number right after the key
                count[t]++;
                if (count[t] > count[best]) {
                    best = t;
                }
            }
        }
        return best;
    }
}
