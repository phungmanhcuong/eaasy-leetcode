class Solution {
    private final Map<Integer, int[]> memo = new HashMap<>();

    public int[] beautifulArray(int n) {
        if (n == 1) {
            return new int[] {1};
        }
        if (memo.containsKey(n)) {
            return memo.get(n);
        }
        int[] res = new int[n];
        int idx = 0;
        for (int x : beautifulArray((n + 1) / 2)) {
            res[idx++] = 2 * x - 1; // the odd numbers 1, 3, 5, ... in a beautiful order
        }
        for (int x : beautifulArray(n / 2)) {
            res[idx++] = 2 * x; // the even numbers 2, 4, 6, ... in a beautiful order
        }
        memo.put(n, res);
        return res;
    }
}
