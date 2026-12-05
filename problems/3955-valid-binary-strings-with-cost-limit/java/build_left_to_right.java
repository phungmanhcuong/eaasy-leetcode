class Solution {
    public List<String> generateValidStrings(int n, int k) {
        List<String> res = new ArrayList<>();
        build(new char[n], 0, 0, n, k, res);
        return res;
    }

    private void build(char[] cur, int pos, int cost, int n, int k, List<String> res) {
        if (pos == n) {
            res.add(new String(cur));
            return;
        }
        cur[pos] = '0';
        build(cur, pos + 1, cost, n, k, res);
        if ((pos == 0 || cur[pos - 1] == '0') && cost + pos <= k) { // no two 1s together, cost within k
            cur[pos] = '1';
            build(cur, pos + 1, cost + pos, n, k, res);
            cur[pos] = '0';
        }
    }
}
