class Solution {
    public String maxValue(String n, int x) {
        char d = (char) ('0' + x);
        boolean negative = n.charAt(0) == '-';
        int i = negative ? 1 : 0;
        while (i < n.length()) {
            char c = n.charAt(i);
            // positive: put x before a smaller digit; negative: before a larger digit (smaller absolute value)
            if (negative ? c > d : c < d) {
                break;
            }
            i++;
        }
        return n.substring(0, i) + d + n.substring(i);
    }
}
