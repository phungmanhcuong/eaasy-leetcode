class Solution {
    public List<Integer> survivedRobotsHealths(int[] positions, int[] healths, String directions) {
        int n = positions.length;
        int[] h = healths.clone();
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(positions[a], positions[b])); // left to right
        Deque<Integer> right = new ArrayDeque<>(); // robots moving right that are still alive
        for (int i : order) {
            if (directions.charAt(i) == 'R') {
                right.push(i);
                continue;
            }
            while (h[i] > 0 && !right.isEmpty()) { // a left-mover meets the nearest right-mover
                int j = right.peek();
                if (h[j] < h[i]) {
                    h[j] = 0;
                    right.pop();
                    h[i]--;
                } else if (h[j] > h[i]) {
                    h[i] = 0;
                    h[j]--;
                } else {
                    h[i] = 0;
                    h[j] = 0;
                    right.pop();
                }
            }
        }
        List<Integer> res = new ArrayList<>();
        for (int v : h) {
            if (v > 0) {
                res.add(v); // survivors, in the input order
            }
        }
        return res;
    }
}
