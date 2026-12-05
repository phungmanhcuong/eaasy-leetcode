class Solution {
    private String s;
    private int pos;

    public String decodeString(String s) {
        this.s = s;
        pos = 0;
        return decode();
    }

    /** Decodes from pos up to the end of the string or the ']' that closes the current group (not consumed). */
    private String decode() {
        StringBuilder res = new StringBuilder();
        while (pos < s.length() && s.charAt(pos) != ']') {
            char c = s.charAt(pos);
            if (Character.isDigit(c)) {
                int times = 0;
                while (Character.isDigit(s.charAt(pos))) {
                    times = times * 10 + (s.charAt(pos++) - '0');
                }
                pos++; // '['
                String inner = decode();
                pos++; // ']'
                for (int i = 0; i < times; i++) {
                    res.append(inner);
                }
            } else {
                res.append(c);
                pos++;
            }
        }
        return res.toString();
    }
}
