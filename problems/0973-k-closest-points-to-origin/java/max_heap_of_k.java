class Solution {
    public int[][] kClosest(int[][] points, int k) {
        // the farthest of the kept points on top, ready to be replaced
        PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> Integer.compare(b[0] * b[0] + b[1] * b[1], a[0] * a[0] + a[1] * a[1]));
        for (int[] p : points) {
            heap.add(p);
            if (heap.size() > k) {
                heap.poll(); // drop the farthest: k closest remain
            }
        }
        return heap.toArray(new int[0][]);
    }
}
