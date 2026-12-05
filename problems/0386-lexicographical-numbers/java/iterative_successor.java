class Solution {
    public List<Integer> lexicalOrder(int n) {
        List<Integer> res = new ArrayList<>(n);
        int cur = 1;
        for (int i = 0; i < n; i++) {
            res.add(cur);
            if ((long) cur * 10 <= n) {
                cur *= 10; // go one level deeper: append a 0
            } else {
                // no child: climb while the current number has no next sibling
                while (cur % 10 == 9 || cur == n) {
                    cur /= 10;
                }
                cur++; // the next sibling
            }
        }
        return res;
    }
}
