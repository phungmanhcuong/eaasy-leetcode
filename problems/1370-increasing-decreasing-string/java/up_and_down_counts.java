class Solution {
    public String sortString(String s) {
        int[] count = new int[26];
        for (char ch : s.toCharArray()) {
            count[ch - 'a']++;
        }
        StringBuilder sb = new StringBuilder();
        while (sb.length() < s.length()) {
            for (int c = 0; c < 26; c++) { // going up: each letter once
                if (count[c] > 0) {
                    sb.append((char) ('a' + c));
                    count[c]--;
                }
            }
            for (int c = 25; c >= 0; c--) { // going down: each letter once
                if (count[c] > 0) {
                    sb.append((char) ('a' + c));
                    count[c]--;
                }
            }
        }
        return sb.toString();
    }
}
