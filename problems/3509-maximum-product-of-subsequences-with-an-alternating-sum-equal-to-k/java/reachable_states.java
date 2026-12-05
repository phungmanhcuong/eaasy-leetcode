class Solution {
    public int maxProduct(int[] nums, int k, int limit) {
        final int over = -1; // marker: product above the limit
        // key = alternating sum * 2 + length parity (0 even, 1 odd)
        Map<Integer, Set<Integer>> states = new HashMap<>();
        for (int x : nums) {
            Map<Integer, Set<Integer>> next = new HashMap<>();
            for (Map.Entry<Integer, Set<Integer>> e : states.entrySet()) {
                next.computeIfAbsent(e.getKey(), z -> new HashSet<>()).addAll(e.getValue()); // skip x
            }
            next.computeIfAbsent(x * 2 + 1, z -> new HashSet<>()).add(x > limit ? over : x); // x starts it
            for (Map.Entry<Integer, Set<Integer>> e : states.entrySet()) {
                int sum = Math.floorDiv(e.getKey(), 2);
                int parity = Math.floorMod(e.getKey(), 2);
                int newSum = parity == 0 ? sum + x : sum - x; // even length so far: x is added
                int key = newSum * 2 + (1 - parity);
                Set<Integer> target = next.computeIfAbsent(key, z -> new HashSet<>());
                for (int p : e.getValue()) {
                    int q;
                    if (x == 0) {
                        q = 0; // a 0 makes any product 0
                    } else if (p == over) {
                        q = over;
                    } else {
                        q = (long) p * x > limit ? over : p * x;
                    }
                    target.add(q);
                }
            }
            states = next;
        }
        int best = -1;
        for (int parity = 0; parity < 2; parity++) {
            Set<Integer> s = states.get(k * 2 + parity);
            if (s != null) {
                for (int p : s) {
                    best = Math.max(best, p); // the marker is -1, so it never wins
                }
            }
        }
        return best;
    }
}
