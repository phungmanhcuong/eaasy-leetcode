class Solution {
    public List<List<Integer>> getSkyline(int[][] buildings) {
        // the x positions where the outline can change: every left and right edge
        int n = buildings.length;
        int[] xs = new int[2 * n];
        for (int i = 0; i < n; i++) {
            xs[2 * i] = buildings[i][0];
            xs[2 * i + 1] = buildings[i][1];
        }
        Arrays.sort(xs);
        // live buildings as {height, right edge}, tallest on top; ended ones are removed lazily
        PriorityQueue<int[]> live = new PriorityQueue<>((a, b) -> Integer.compare(b[0], a[0]));
        List<List<Integer>> res = new ArrayList<>();
        int next = 0; // next building to add (the input is sorted by left edge)
        int prevHeight = 0;
        for (int k = 0; k < xs.length; k++) {
            int x = xs[k];
            if (k > 0 && x == xs[k - 1]) {
                continue; // each x is handled once
            }
            while (next < n && buildings[next][0] <= x) {
                live.add(new int[] {buildings[next][2], buildings[next][1]});
                next++;
            }
            while (!live.isEmpty() && live.peek()[1] <= x) {
                live.poll(); // the tallest one has ended at or before x: it does not count any more
            }
            int height = live.isEmpty() ? 0 : live.peek()[0];
            if (height != prevHeight) {
                res.add(List.of(x, height));
                prevHeight = height;
            }
        }
        return res;
    }
}
