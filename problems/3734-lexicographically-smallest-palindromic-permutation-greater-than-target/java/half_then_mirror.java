class Solution {
    public String lexPalindromicPermutation(String s, String target) {
        int n = s.length();
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            cnt[c - 'a']++;
        }
        int odd = 0;
        String middle = "";
        int[] half = new int[26];
        for (int c = 0; c < 26; c++) {
            if (cnt[c] % 2 == 1) {
                odd++;
                middle = String.valueOf((char) ('a' + c));
            }
            half[c] = cnt[c] / 2;
        }
        if (odd > 1) {
            return ""; // no palindrome at all
        }
        int h = n / 2;
        int[][] left = new int[h + 1][]; // letters unused after copying target[0..i-1] into the half
        left[0] = half.clone();
        int copy = 0;
        for (int i = 0; i < h; i++) {
            int[] next = left[i].clone();
            if (--next[target.charAt(i) - 'a'] < 0) {
                break;
            }
            left[i + 1] = next;
            copy = i + 1;
        }
        if (copy == h) { // the half equal to target's first half
            String p = build(target.substring(0, h), middle);
            if (p.compareTo(target) > 0) {
                return p;
            }
        }
        for (int i = Math.min(copy, h - 1); i >= 0; i--) {
            for (int c = target.charAt(i) - 'a' + 1; c < 26; c++) {
                if (left[i][c] > 0) { // bigger at spot i, smallest rest
                    StringBuilder sb = new StringBuilder(target.substring(0, i));
                    sb.append((char) ('a' + c));
                    int[] rest = left[i].clone();
                    rest[c]--;
                    for (int d = 0; d < 26; d++) {
                        for (int t = 0; t < rest[d]; t++) {
                            sb.append((char) ('a' + d));
                        }
                    }
                    return build(sb.toString(), middle);
                }
            }
        }
        return "";
    }

    private String build(String half, String middle) {
        return half + middle + new StringBuilder(half).reverse();
    }
}
