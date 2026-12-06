class Solution {
    public int findRotateSteps(String ring, String key) {
        int n = ring.length();
        List<List<Integer>> positions = new ArrayList<>(); // positions of each letter on the ring
        for (int c = 0; c < 26; c++) {
            positions.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            positions.get(ring.charAt(i) - 'a').add(i);
        }
        // cost[p]: fewest rotation steps so far with ring position p at the top (only for the last key letter)
        int[] cost = new int[n];
        List<Integer> prev = List.of(0); // before the first letter the ring is at position 0
        for (int i = 0; i < key.length(); i++) {
            char c = key.charAt(i); // read key without copying it
            List<Integer> cur = positions.get(c - 'a');
            int[] next = new int[n];
            for (int p : cur) {
                int best = Integer.MAX_VALUE;
                for (int q : prev) {
                    int d = Math.abs(p - q);
                    best = Math.min(best, cost[q] + Math.min(d, n - d)); // rotate either way round
                }
                next[p] = best;
            }
            cost = next;
            prev = cur;
        }
        int best = Integer.MAX_VALUE;
        for (int p : prev) {
            best = Math.min(best, cost[p]);
        }
        return best + key.length(); // one button press per letter
    }
}
