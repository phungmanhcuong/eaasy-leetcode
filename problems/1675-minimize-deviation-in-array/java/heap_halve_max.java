class Solution {
    public int minimumDeviation(int[] nums) {
        PriorityQueue<Integer> heap = new PriorityQueue<>(Collections.reverseOrder()); // largest on top
        int min = Integer.MAX_VALUE;
        for (int x : nums) {
            int top = x % 2 == 1 ? x * 2 : x; // each number at its largest possible value
            heap.add(top);
            min = Math.min(min, top);
        }
        int best = Integer.MAX_VALUE;
        while (true) {
            int max = heap.poll();
            best = Math.min(best, max - min);
            if (max % 2 == 1) {
                return best; // the largest number cannot shrink any more
            }
            heap.add(max / 2); // only shrinking the maximum can help
            min = Math.min(min, max / 2);
        }
    }
}
