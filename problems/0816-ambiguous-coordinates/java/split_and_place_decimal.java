class Solution {
    public List<String> ambiguousCoordinates(String s) {
        String digits = s.substring(1, s.length() - 1);
        List<String> res = new ArrayList<>();
        for (int cut = 1; cut < digits.length(); cut++) {
            for (String x : readings(digits.substring(0, cut))) {
                for (String y : readings(digits.substring(cut))) {
                    res.add("(" + x + ", " + y + ")");
                }
            }
        }
        return res;
    }

    /** Every valid way to write these digits as a number, with at most one decimal point. */
    private List<String> readings(String d) {
        List<String> out = new ArrayList<>();
        if (d.length() == 1 || d.charAt(0) != '0') {
            out.add(d); // an integer: no leading zero unless it is exactly "0"
        }
        for (int i = 1; i < d.length(); i++) {
            String whole = d.substring(0, i);
            String frac = d.substring(i);
            boolean wholeOk = whole.length() == 1 || whole.charAt(0) != '0'; // "0" or no leading zero
            boolean fracOk = frac.charAt(frac.length() - 1) != '0'; // no trailing zero after the point
            if (wholeOk && fracOk) {
                out.add(whole + "." + frac);
            }
        }
        return out;
    }
}
