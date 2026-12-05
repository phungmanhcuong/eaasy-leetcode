class Solution {
    public String repeatLimitedString(String s, int repeatLimit) {
        int[] count = new int[26];
        for (char c : s.toCharArray()) {
            count[c - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        for (int c = 25; c >= 0; ) {
            if (count[c] == 0) {
                c--;
                continue;
            }
            int take = Math.min(count[c], repeatLimit); // as many as allowed in a row
            for (int i = 0; i < take; i++) {
                sb.append((char) ('a' + c));
            }
            count[c] -= take;
            if (count[c] == 0) {
                continue;
            }
            int b = c - 1; // the limit is hit: we need one smaller letter as a break
            while (b >= 0 && count[b] == 0) {
                b--;
            }
            if (b < 0) {
                break; // no break left: the remaining copies cannot be used
            }
            sb.append((char) ('a' + b));
            count[b]--;
        }
        return sb.toString();
    }
}
