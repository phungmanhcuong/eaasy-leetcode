class Solution {
    public int[] resultsArray(int[][] queries, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder()); // the k smallest, biggest on top
        int[] res = new int[queries.length];
        for (int i = 0; i < queries.length; i++) {
            heap.add(Math.abs(queries[i][0]) + Math.abs(queries[i][1]));
            if (heap.size() > k) {
                heap.poll(); // no longer among the k nearest
            }
            res[i] = heap.size() == k ? heap.peek() : -1;
        }
        return res;
    }
}
