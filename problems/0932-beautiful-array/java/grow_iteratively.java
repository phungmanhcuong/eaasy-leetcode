class Solution {
    public int[] beautifulArray(int n) {
        List<Integer> cur = new ArrayList<>();
        cur.add(1);
        while (cur.size() < n) {
            List<Integer> next = new ArrayList<>();
            for (int x : cur) {
                if (2 * x - 1 <= n) {
                    next.add(2 * x - 1);
                }
            }
            for (int x : cur) {
                if (2 * x <= n) {
                    next.add(2 * x);
                }
            }
            cur = next; // a beautiful arrangement of 1..min(n, 2 * previous size)
        }
        int[] res = new int[n];
        for (int i = 0; i < n; i++) {
            res[i] = cur.get(i);
        }
        return res;
    }
}
