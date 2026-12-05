class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        build(s, 0, new ArrayList<>(), res);
        return res;
    }

    private void build(String s, int pos, List<String> parts, List<String> res) {
        int left = 4 - parts.size(); // parts still to choose
        int chars = s.length() - pos; // characters still to use
        if (chars < left || chars > 3 * left) {
            return; // each part has 1 to 3 digits: this cannot work out
        }
        if (left == 0) {
            res.add(String.join(".", parts)); // chars is 0 here, by the test above
            return;
        }
        for (int len = 1; len <= 3 && pos + len <= s.length(); len++) {
            String part = s.substring(pos, pos + len);
            if ((len > 1 && part.charAt(0) == '0') || Integer.parseInt(part) > 255) {
                break; // a leading zero or a value above 255: longer parts are invalid too
            }
            parts.add(part);
            build(s, pos + len, parts, res);
            parts.remove(parts.size() - 1);
        }
    }
}
