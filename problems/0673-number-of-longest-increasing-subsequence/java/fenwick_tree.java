class Solution {
    private int[] treeLen; // per Fenwick node: the best length among the ranks it covers
    private int[] treeCnt; // and the number of subsequences with that length

    public int findNumberOfLIS(int[] nums) {
        int[] sorted = Arrays.stream(nums).distinct().sorted().toArray();
        int m = sorted.length;
        treeLen = new int[m + 1];
        treeCnt = new int[m + 1];
        for (int x : nums) {
            int rank = Arrays.binarySearch(sorted, x) + 1; // 1-based rank of x
            // best over all strictly smaller values
            int len = 0;
            int cnt = 0;
            for (int i = rank - 1; i > 0; i -= i & -i) {
                if (treeLen[i] > len) {
                    len = treeLen[i];
                    cnt = treeCnt[i];
                } else if (treeLen[i] == len) {
                    cnt += treeCnt[i];
                }
            }
            len++;
            cnt = Math.max(cnt, 1); // x alone when nothing smaller precedes it
            for (int i = rank; i <= m; i += i & -i) {
                if (len > treeLen[i]) {
                    treeLen[i] = len;
                    treeCnt[i] = cnt;
                } else if (len == treeLen[i]) {
                    treeCnt[i] += cnt;
                }
            }
        }
        int len = 0;
        int cnt = 0;
        for (int i = m; i > 0; i -= i & -i) {
            if (treeLen[i] > len) {
                len = treeLen[i];
                cnt = treeCnt[i];
            } else if (treeLen[i] == len) {
                cnt += treeCnt[i];
            }
        }
        return cnt;
    }
}
