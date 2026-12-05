class Solution {
    public long maxKelements(int[] nums, int k) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder());
        for (int x : nums) {
            heap.add(x);
        }
        long score = 0;
        for (int i = 0; i < k; i++) {
            int top = heap.poll(); // the largest number gives the most
            score += top;
            heap.add((top + 2) / 3); // a third of it, rounded up
        }
        return score;
    }
}
