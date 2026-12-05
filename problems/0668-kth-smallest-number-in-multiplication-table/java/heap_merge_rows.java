class Solution {
    public int findKthNumber(int m, int n, int k) {
        // entries {value, row, column}; each row i is the sorted list i, 2i, ..., ni
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        for (int i = 1; i <= m; i++) {
            heap.add(new int[] {i, i, 1});
        }
        for (int popped = 1; popped < k; popped++) {
            int[] top = heap.poll();
            if (top[2] < n) {
                heap.add(new int[] {top[0] + top[1], top[1], top[2] + 1}); // the next entry of the same row
            }
        }
        return heap.peek()[0];
    }
}
