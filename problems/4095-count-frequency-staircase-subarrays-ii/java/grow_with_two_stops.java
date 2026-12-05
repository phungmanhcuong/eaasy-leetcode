class Solution {
    public int countStaircase(int[] nums) {
        int n = nums.length;
        int[] count = new int[100_001];
        int[] rank = new int[100_001];
        int total = 0;
        for (int l = 0; l < n; l++) {
            int distinct = 0;
            int good = 0; // values whose count equals their rank
            int r = l;
            for (; r < n; r++) {
                int v = nums[r];
                if (count[v] == 0) {
                    rank[v] = ++distinct; // ranks follow the order of first appearance
                    if ((long) distinct * (distinct + 1) / 2 > n - l) {
                        r++;
                        break; // a staircase with this many values cannot fit any more
                    }
                } else if (count[v] == rank[v]) {
                    good--;
                }
                count[v]++;
                if (count[v] > rank[v]) {
                    r++;
                    break; // too many copies: it can never be fixed by growing
                }
                if (count[v] == rank[v]) {
                    good++;
                }
                if (good == distinct) {
                    total++; // counts are exactly 1, 2, ..., k
                }
            }
            for (int i = l; i < r; i++) {
                count[nums[i]] = 0; // reset what this start touched
            }
        }
        return total;
    }
}
