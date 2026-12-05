class Solution {
    public String processStr(String s) {
        StringBuilder res = new StringBuilder();
        for (char c : s.toCharArray()) {
            if (c == '*') {
                if (res.length() > 0) {
                    res.deleteCharAt(res.length() - 1); // remove the last letter
                }
            } else if (c == '#') {
                res.append(res.toString()); // add a copy of itself
            } else if (c == '%') {
                res.reverse();
            } else {
                res.append(c);
            }
        }
        return res.toString();
    }
}
