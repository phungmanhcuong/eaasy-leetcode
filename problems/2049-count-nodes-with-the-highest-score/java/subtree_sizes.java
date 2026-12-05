class Solution {
    public int countHighestScoreNodes(int[] parents) {
        int n = parents.length;
        int[] childCount = new int[n];
        for (int i = 1; i < n; i++) {
            childCount[parents[i]]++;
        }
        int[] size = new int[n];
        Arrays.fill(size, 1);
        long[] score = new long[n];
        Arrays.fill(score, 1);
        Deque<Integer> leaves = new ArrayDeque<>(); // process children before parents
        for (int i = 0; i < n; i++) {
            if (childCount[i] == 0) {
                leaves.add(i);
            }
        }
        while (!leaves.isEmpty()) {
            int v = leaves.poll();
            if (n - size[v] > 0) {
                score[v] *= n - size[v]; // the part above v
            }
            int p = parents[v];
            if (p >= 0) {
                size[p] += size[v];
                score[p] *= size[v]; // v's subtree is one part when p is removed
                if (--childCount[p] == 0) {
                    leaves.add(p);
                }
            }
        }
        long best = 0;
        int count = 0;
        for (long s : score) {
            if (s > best) {
                best = s;
                count = 1;
            } else if (s == best) {
                count++;
            }
        }
        return count;
    }
}
