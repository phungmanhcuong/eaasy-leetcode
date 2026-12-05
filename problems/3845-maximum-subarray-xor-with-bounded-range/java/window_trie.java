class Solution {
    private static final int BITS = 15;
    private int[][] child;
    private int[] cnt;
    private int size = 1;

    public int maxXor(int[] nums, int k) {
        int n = nums.length;
        child = new int[(n + 1) * (BITS + 1) + 1][2];
        cnt = new int[(n + 1) * (BITS + 1) + 1];
        int[] pre = new int[n + 1];
        for (int i = 0; i < n; i++) {
            pre[i + 1] = pre[i] ^ nums[i];
        }
        Deque<Integer> maxQ = new ArrayDeque<>();
        Deque<Integer> minQ = new ArrayDeque<>();
        int left = 0;
        int best = 0;
        for (int r = 0; r < n; r++) {
            insert(pre[r], 1); // r can now be a left end
            while (!maxQ.isEmpty() && nums[maxQ.peekLast()] <= nums[r]) {
                maxQ.pollLast();
            }
            maxQ.addLast(r);
            while (!minQ.isEmpty() && nums[minQ.peekLast()] >= nums[r]) {
                minQ.pollLast();
            }
            minQ.addLast(r);
            while (nums[maxQ.peekFirst()] - nums[minQ.peekFirst()] > k) {
                insert(pre[left], -1); // left is no longer allowed
                left++;
                if (maxQ.peekFirst() < left) {
                    maxQ.pollFirst();
                }
                if (minQ.peekFirst() < left) {
                    minQ.pollFirst();
                }
            }
            best = Math.max(best, query(pre[r + 1]));
        }
        return best;
    }

    private void insert(int x, int d) {
        int node = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int bit = x >> b & 1;
            if (child[node][bit] == 0) {
                child[node][bit] = size++;
            }
            node = child[node][bit];
            cnt[node] += d;
        }
    }

    private int query(int x) { // best x ^ y over the y in the trie
        int node = 0;
        int res = 0;
        for (int b = BITS - 1; b >= 0; b--) {
            int want = (x >> b & 1) ^ 1; // the opposite bit gives a 1 here
            int c = child[node][want];
            if (c != 0 && cnt[c] > 0) {
                res |= 1 << b;
                node = c;
            } else {
                node = child[node][want ^ 1];
            }
        }
        return res;
    }
}
