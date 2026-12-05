class Solution {
    public int minimumValueSum(int[] nums, int[] andValues) {
        int m = andValues.length;
        // state key: piece number * 2^20 + (AND of the open piece); value: cheapest total of closed pieces
        Map<Long, Integer> states = new HashMap<>();
        final int all = (1 << 20) - 1; // "no number yet": every bit set
        states.put(key(0, all), 0);
        for (int x : nums) {
            Map<Long, Integer> next = new HashMap<>();
            for (Map.Entry<Long, Integer> e : states.entrySet()) {
                int j = (int) (e.getKey() >> 20);
                if (j == m) {
                    continue; // every piece is closed; no number may be left over
                }
                int a = (int) (e.getKey() & all) & x; // x joins the open piece
                int cost = e.getValue();
                if ((a & andValues[j]) != andValues[j]) {
                    continue; // a bit the target needs is gone for good
                }
                next.merge(key(j, a), cost, Math::min); // keep the piece open
                if (a == andValues[j]) {
                    next.merge(key(j + 1, all), cost + x, Math::min); // close it here; its value is x
                }
            }
            states = next;
        }
        Integer best = states.get(key(m, all));
        return best == null ? -1 : best;
    }

    private long key(int j, int a) {
        return ((long) j << 20) | a;
    }
}
