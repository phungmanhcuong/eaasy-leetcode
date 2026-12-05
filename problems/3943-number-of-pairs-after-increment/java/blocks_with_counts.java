class Solution {
    public int[] numberOfPairs(int[] nums1, int[] nums2, int[][] queries) {
        int n = nums2.length;
        int size = Math.max(1, (int) Math.sqrt(n * 2.5)); // block length
        int blocks = (n + size - 1) / size;
        long[] val = new long[n];
        long[] pending = new long[blocks]; // added to every number of the block, not yet written
        List<Map<Long, Integer>> count = new ArrayList<>();
        for (int b = 0; b < blocks; b++) {
            count.add(new HashMap<>());
        }
        for (int i = 0; i < n; i++) {
            val[i] = nums2[i];
            count.get(i / size).merge(val[i], 1, Integer::sum);
        }
        List<Integer> res = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int x = q[1];
                int y = q[2];
                long add = q[3];
                for (int i = x; i <= y; ) {
                    int b = i / size;
                    int blockEnd = Math.min(n, (b + 1) * size) - 1;
                    if (i == b * size && blockEnd <= y) {
                        pending[b] += add; // the whole block
                        i = blockEnd + 1;
                    } else {
                        Map<Long, Integer> c = count.get(b);
                        c.merge(val[i], -1, Integer::sum); // one number at a time
                        val[i] += add;
                        c.merge(val[i], 1, Integer::sum);
                        i++;
                    }
                }
            } else {
                long tot = q[1];
                long pairs = 0;
                for (int a : nums1) {
                    for (int b = 0; b < blocks; b++) {
                        pairs += count.get(b).getOrDefault(tot - a - pending[b], 0); // stored value + pending = tot - a
                    }
                }
                res.add((int) pairs);
            }
        }
        int[] ans = new int[res.size()];
        for (int i = 0; i < ans.length; i++) {
            ans[i] = res.get(i);
        }
        return ans;
    }
}
