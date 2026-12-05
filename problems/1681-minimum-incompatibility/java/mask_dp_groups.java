class Solution {
    public int minimumIncompatibility(int[] nums, int k) {
        int n = nums.length;
        int size = n / k;
        int full = (1 << n) - 1;
        int[] cost = new int[1 << n]; // cost[mask]: max - min of a valid group, or -1
        Arrays.fill(cost, -1);
        for (int mask = 1; mask <= full; mask++) {
            if (Integer.bitCount(mask) != size) {
                continue;
            }
            boolean[] seen = new boolean[n + 1];
            int lo = Integer.MAX_VALUE;
            int hi = Integer.MIN_VALUE;
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                if ((mask >> i & 1) == 1) {
                    if (seen[nums[i]]) {
                        ok = false; // a value repeated inside the group
                    }
                    seen[nums[i]] = true;
                    lo = Math.min(lo, nums[i]);
                    hi = Math.max(hi, nums[i]);
                }
            }
            if (ok) {
                cost[mask] = hi - lo;
            }
        }
        final int none = Integer.MAX_VALUE / 2;
        int[] best = new int[1 << n]; // best[used]: cheapest total for groups made of exactly these numbers
        Arrays.fill(best, none);
        best[0] = 0;
        for (int used = 0; used < full; used++) {
            if (best[used] == none || Integer.bitCount(used) % size != 0) {
                continue;
            }
            int free = full & ~used;
            int low = free & -free; // the next group must contain the lowest unused number
            int rest = free ^ low;
            for (int sub = rest; ; sub = (sub - 1) & rest) {
                int group = sub | low;
                if (cost[group] >= 0) {
                    best[used | group] = Math.min(best[used | group], best[used] + cost[group]);
                }
                if (sub == 0) {
                    break;
                }
            }
        }
        return best[full] == none ? -1 : best[full];
    }
}
