class Solution {
    public String lexGreaterPermutation(String s, String target) {
        int n = s.length();
        int[] have = new int[26];
        for (char c : s.toCharArray()) {
            have[c - 'a']++;
        }
        int[][] left = new int[n + 1][]; // left[i]: letters still unused after copying target[0..i-1]
        left[0] = have.clone();
        int canCopy = 0; // how long a prefix of target we can copy
        for (int i = 0; i < n; i++) {
            int[] next = left[i].clone();
            if (--next[target.charAt(i) - 'a'] < 0) {
                break;
            }
            left[i + 1] = next;
            canCopy = i + 1;
        }
        for (int i = Math.min(canCopy, n - 1); i >= 0; i--) { // copy target[0..i-1], then go bigger at i
            int[] cnt = left[i];
            for (int c = target.charAt(i) - 'a' + 1; c < 26; c++) {
                if (cnt[c] > 0) { // the smallest letter bigger than target[i]
                    StringBuilder sb = new StringBuilder(target.substring(0, i));
                    sb.append((char) ('a' + c));
                    int[] rest = cnt.clone();
                    rest[c]--;
                    for (int d = 0; d < 26; d++) {
                        for (int t = 0; t < rest[d]; t++) {
                            sb.append((char) ('a' + d)); // the rest as small as possible
                        }
                    }
                    return sb.toString();
                }
            }
        }
        return "";
    }
}
