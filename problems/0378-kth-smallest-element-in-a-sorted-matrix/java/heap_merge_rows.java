class Solution {
    public int kthSmallest(int[][] matrix, int k) {
        int n = matrix.length;
        // entries {row, col}; the smallest value on top
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(matrix[a[0]][a[1]], matrix[b[0]][b[1]]));
        for (int r = 0; r < Math.min(n, k); r++) {
            heap.add(new int[] {r, 0}); // every row starts with its smallest element
        }
        for (int i = 1; i < k; i++) { // remove the k - 1 smallest
            int[] top = heap.poll();
            if (top[1] + 1 < n) {
                heap.add(new int[] {top[0], top[1] + 1});
            }
        }
        int[] top = heap.peek();
        return matrix[top[0]][top[1]];
    }
}
