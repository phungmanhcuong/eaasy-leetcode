class Solution {
    public List<String> validStrings(int n) {
        List<String> res = new ArrayList<>();
        build(new StringBuilder(), n, res);
        return res;
    }

    private void build(StringBuilder sb, int n, List<String> res) {
        if (sb.length() == n) {
            res.add(sb.toString());
            return;
        }
        if (sb.length() == 0 || sb.charAt(sb.length() - 1) == '1') { // no two 0s in a row
            sb.append('0');
            build(sb, n, res);
            sb.setLength(sb.length() - 1);
        }
        sb.append('1');
        build(sb, n, res);
        sb.setLength(sb.length() - 1);
    }
}
