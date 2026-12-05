class Solution {
    public int minIncrementForUnique(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] count = new int[max + nums.length + 1]; // values can be pushed at most n past the maximum
        for (int x : nums) {
            count[x]++;
        }
        int moves = 0;
        for (int v = 0; v + 1 < count.length; v++) {
            if (count[v] > 1) {
                int extra = count[v] - 1; // all but one copy move on to v + 1
                moves += extra;
                count[v + 1] += extra;
            }
        }
        return moves;
    }
}
