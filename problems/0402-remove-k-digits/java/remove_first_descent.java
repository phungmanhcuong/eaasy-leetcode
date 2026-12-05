class Solution {
    public String removeKdigits(String num, int k) {
        StringBuilder sb = new StringBuilder(num);
        for (int r = 0; r < k; r++) {
            int i = 0;
            while (i + 1 < sb.length() && sb.charAt(i) <= sb.charAt(i + 1)) {
                i++; // find the first digit that is larger than the one after it (or the last digit)
            }
            sb.deleteCharAt(i);
        }
        int start = 0;
        while (start < sb.length() && sb.charAt(start) == '0') {
            start++;
        }
        return start == sb.length() ? "0" : sb.substring(start);
    }
}
