class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> res = new ArrayList<>();
        build(new char[2 * n], 0, 0, 0, res);
        return res;
    }

    private void build(char[] cur, int pos, int open, int close, List<String> res) {
        if (pos == cur.length) {
            res.add(new String(cur));
            return;
        }
        if (open < cur.length / 2) { // an opener is allowed while some are left
            cur[pos] = '(';
            build(cur, pos + 1, open + 1, close, res);
        }
        if (close < open) { // a closer is allowed only when something is open
            cur[pos] = ')';
            build(cur, pos + 1, open, close + 1, res);
        }
    }
}
