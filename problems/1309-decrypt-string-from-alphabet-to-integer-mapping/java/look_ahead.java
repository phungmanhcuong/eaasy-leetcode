class Solution {
    public String freqAlphabets(String s) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            int code;
            if (i + 2 < s.length() && s.charAt(i + 2) == '#') {
                code = Integer.parseInt(s.substring(i, i + 2)); // "10#" .. "26#": j .. z
                i += 3;
            } else {
                code = s.charAt(i) - '0'; // "1" .. "9": a .. i
                i += 1;
            }
            sb.append((char) ('a' + code - 1));
        }
        return sb.toString();
    }
}
