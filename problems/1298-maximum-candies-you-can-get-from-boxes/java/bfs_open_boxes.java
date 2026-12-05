class Solution {
    public int maxCandies(int[] status, int[] candies, int[][] keys, int[][] containedBoxes, int[] initialBoxes) {
        int n = status.length;
        boolean[] open = new boolean[n]; // open, or we have its key
        boolean[] held = new boolean[n]; // we have the box but maybe cannot open it yet
        boolean[] used = new boolean[n]; // already opened and emptied
        for (int i = 0; i < n; i++) {
            open[i] = status[i] == 1;
        }
        Deque<Integer> ready = new ArrayDeque<>();
        for (int b : initialBoxes) {
            held[b] = true;
            if (open[b]) {
                ready.add(b);
                used[b] = true;
            }
        }
        int total = 0;
        while (!ready.isEmpty()) {
            int b = ready.poll();
            total += candies[b];
            for (int k : keys[b]) {
                if (!open[k]) {
                    open[k] = true;
                    if (held[k] && !used[k]) { // a box we were holding can now be opened
                        used[k] = true;
                        ready.add(k);
                    }
                }
            }
            for (int inner : containedBoxes[b]) {
                held[inner] = true;
                if (open[inner] && !used[inner]) {
                    used[inner] = true;
                    ready.add(inner);
                }
            }
        }
        return total;
    }
}
