class Solution {
    public int rob(int[] nums) {
        int prev = 0; // best loot from the houses before the previous one
        int cur = 0; // best loot from the houses up to the previous one
        for (int money : nums) {
            int next = Math.max(cur, prev + money); // skip this house, or rob it on top of prev
            prev = cur;
            cur = next;
        }
        return cur;
    }
}
