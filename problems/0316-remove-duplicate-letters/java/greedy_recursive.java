class Solution {
    public String removeDuplicateLetters(String s) {
        StringBuilder res = new StringBuilder();
        while (!s.isEmpty()) {
            int[] left = new int[26]; // copies of each letter still ahead
            for (char c : s.toCharArray()) {
                left[c - 'a']++;
            }
            // the smallest letter in the longest prefix that does not use up the last copy of any letter
            int best = 0;
            for (int i = 0; i < s.length(); i++) {
                if (s.charAt(i) < s.charAt(best)) {
                    best = i;
                }
                if (--left[s.charAt(i) - 'a'] == 0) {
                    break; // this letter does not occur again: the first result letter is at or before here
                }
            }
            char pick = s.charAt(best);
            res.append(pick);
            s = s.substring(best + 1).replace(String.valueOf(pick), ""); // continue behind it, without that letter
        }
        return res.toString();
    }
}
