class Solution {
    public int[] smallestRange(List<List<Integer>> nums) {
        // entries {value, list index, position in that list}; the smallest value on top
        PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) -> Integer.compare(a[0], b[0]));
        int max = Integer.MIN_VALUE; // largest value among the current picks
        for (int i = 0; i < nums.size(); i++) {
            int v = nums.get(i).get(0);
            heap.add(new int[] {v, i, 0});
            max = Math.max(max, v);
        }
        int bestLo = heap.peek()[0];
        int bestHi = max;
        while (true) {
            int[] top = heap.poll(); // the smallest pick: the range is [top, max]
            if (max - top[0] < bestHi - bestLo) {
                bestLo = top[0];
                bestHi = max;
            }
            List<Integer> list = nums.get(top[1]);
            if (top[2] + 1 == list.size()) {
                break; // this list has no larger element: the minimum cannot be raised any further
            }
            int next = list.get(top[2] + 1);
            heap.add(new int[] {next, top[1], top[2] + 1});
            max = Math.max(max, next);
        }
        return new int[] {bestLo, bestHi};
    }
}
