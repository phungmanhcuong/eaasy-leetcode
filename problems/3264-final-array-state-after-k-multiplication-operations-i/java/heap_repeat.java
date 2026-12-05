class Solution {
    public int[] getFinalState(int[] nums, int k, int multiplier) {
        int[] a = nums.clone();
        PriorityQueue<Integer> heap = new PriorityQueue<>((x, y) -> a[x] != a[y] ? Integer.compare(a[x], a[y]) : x - y);
        for (int i = 0; i < a.length; i++) {
            heap.add(i);
        }
        for (int t = 0; t < k; t++) {
            int i = heap.poll(); // the smallest, first one on ties
            a[i] *= multiplier;
            heap.add(i);
        }
        return a;
    }
}
