class Solution {
    public int maxRemoval(int[] nums, int[][] queries) {
        int n = nums.length;
        int[][] q = queries.clone();
        Arrays.sort(q, (a, b) -> Integer.compare(a[0], b[0])); // by start
        PriorityQueue<Integer> started = new PriorityQueue<>(Collections.reverseOrder()); // right ends
        int[] diff = new int[n + 1];
        int cover = 0; // queries in use that cover index i
        int used = 0;
        int p = 0;
        for (int i = 0; i < n; i++) {
            cover += diff[i];
            while (p < q.length && q[p][0] <= i) {
                started.add(q[p++][1]);
            }
            while (cover < nums[i]) {
                if (started.isEmpty() || started.peek() < i) {
                    return -1; // no query can still lower index i
                }
                int r = started.poll(); // the one that reaches furthest helps the most later
                cover++;
                diff[r + 1]--;
                used++;
            }
        }
        return queries.length - used;
    }
}
