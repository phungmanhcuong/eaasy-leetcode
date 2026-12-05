class Solution {
    public int minSplitMerge(int[] nums1, int[] nums2) {
        String start = Arrays.toString(nums1);
        String goal = Arrays.toString(nums2);
        Map<String, Integer> dist = new HashMap<>();
        Deque<int[]> queue = new ArrayDeque<>();
        dist.put(start, 0);
        queue.add(nums1.clone());
        int n = nums1.length;
        while (!queue.isEmpty()) {
            int[] a = queue.poll();
            String key = Arrays.toString(a);
            int d = dist.get(key);
            if (key.equals(goal)) {
                return d;
            }
            for (int l = 0; l < n; l++) {
                for (int r = l; r < n; r++) { // cut out a[l .. r]
                    int len = r - l + 1;
                    int[] rest = new int[n - len];
                    int t = 0;
                    for (int i = 0; i < n; i++) {
                        if (i < l || i > r) {
                            rest[t++] = a[i];
                        }
                    }
                    for (int pos = 0; pos <= rest.length; pos++) { // paste it back at pos
                        int[] b = new int[n];
                        int u = 0;
                        for (int i = 0; i < pos; i++) {
                            b[u++] = rest[i];
                        }
                        for (int i = l; i <= r; i++) {
                            b[u++] = a[i];
                        }
                        for (int i = pos; i < rest.length; i++) {
                            b[u++] = rest[i];
                        }
                        String bk = Arrays.toString(b);
                        if (!dist.containsKey(bk)) {
                            dist.put(bk, d + 1);
                            queue.add(b);
                        }
                    }
                }
            }
        }
        return -1;
    }
}
