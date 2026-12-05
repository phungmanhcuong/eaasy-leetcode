class Solution {
    public String lastNonEmptyString(String s) {
        int[] count = new int[26];
        int[] last = new int[26]; // index of each letter's last copy
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
            last[s.charAt(i) - 'a'] = i;
        }
        int top = 0;
        for (int c : count) {
            top = Math.max(top, c);
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            if (count[c] == top && last[c] == i) {
                sb.append(s.charAt(i)); // this last copy survives the final round
            }
        }
        return sb.toString();
    }
}
