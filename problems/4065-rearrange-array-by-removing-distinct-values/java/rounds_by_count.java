class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] count = new int[101];
        int rounds = 0;
        for (int x : nums) {
            rounds = Math.max(rounds, ++count[x]);
        }
        int[] ans = new int[nums.length];
        int k = 0;
        for (int t = 0; t < rounds; t++) {
            for (int v = 1; v <= 100; v++) {
                if (count[v] > t) {
                    ans[k++] = v; // v still has a copy in round t
                }
            }
        }
        return ans;
    }
}
