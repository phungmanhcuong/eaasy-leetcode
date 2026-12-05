class Solution {
    public List<String> restoreIpAddresses(String s) {
        List<String> res = new ArrayList<>();
        int n = s.length();
        // the parts are s[0..a), s[a..b), s[b..c), s[c..n)
        for (int a = 1; a <= 3 && a < n; a++) {
            for (int b = a + 1; b <= a + 3 && b < n; b++) {
                for (int c = b + 1; c <= b + 3 && c < n; c++) {
                    if (n - c > 3) {
                        continue;
                    }
                    String p1 = s.substring(0, a);
                    String p2 = s.substring(a, b);
                    String p3 = s.substring(b, c);
                    String p4 = s.substring(c);
                    if (valid(p1) && valid(p2) && valid(p3) && valid(p4)) {
                        res.add(p1 + "." + p2 + "." + p3 + "." + p4);
                    }
                }
            }
        }
        return res;
    }

    private boolean valid(String part) {
        if (part.length() > 1 && part.charAt(0) == '0') {
            return false;
        }
        return Integer.parseInt(part) <= 255;
    }
}
