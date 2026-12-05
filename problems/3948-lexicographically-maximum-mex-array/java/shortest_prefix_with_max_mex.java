class Solution {
    public List<Integer> maximumMEX(int[] nums) {
        int n = nums.length;
        int[] sufMex = new int[n + 1]; // MEX of nums[i ..]
        boolean[] present = new boolean[n + 2];
        int mex = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (nums[i] <= n) {
                present[nums[i]] = true;
            }
            while (present[mex]) {
                mex++;
            }
            sufMex[i] = mex;
        }
        List<Integer> res = new ArrayList<>();
        int[] seenAt = new int[n + 2]; // which piece last saw each value (piece numbers start at 1)
        int piece = 0;
        int i = 0;
        while (i < n) {
            int target = sufMex[i]; // the best value this piece can have
            piece++;
            if (target == 0) {
                res.add(0); // nothing helps: take one number so more zeros follow
                i++;
                continue;
            }
            int have = 0; // distinct values below target seen in this piece
            while (have < target) {
                int v = nums[i++];
                if (v < target && seenAt[v] != piece) {
                    seenAt[v] = piece;
                    have++;
                }
            }
            res.add(target);
        }
        return res;
    }
}
