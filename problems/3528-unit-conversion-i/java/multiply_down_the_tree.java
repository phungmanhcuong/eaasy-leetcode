class Solution {
    public int[] baseUnitConversions(int[][] conversions) {
        final long mod = 1_000_000_007L;
        int n = conversions.length + 1;
        List<List<int[]>> children = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            children.add(new ArrayList<>());
        }
        for (int[] c : conversions) {
            children.get(c[0]).add(new int[] {c[1], c[2]});
        }
        long[] amount = new long[n]; // how many of unit i make one unit 0
        amount[0] = 1;
        Deque<Integer> stack = new ArrayDeque<>();
        stack.push(0);
        while (!stack.isEmpty()) {
            int u = stack.pop();
            for (int[] c : children.get(u)) {
                amount[c[0]] = amount[u] * c[1] % mod; // one u is c[1] of the child unit
                stack.push(c[0]);
            }
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = (int) amount[i];
        }
        return res;
    }
}
