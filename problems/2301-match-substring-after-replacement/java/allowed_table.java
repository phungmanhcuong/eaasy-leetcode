class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        boolean[][] allowed = new boolean[128][128]; // allowed[old][new]
        for (char[] m : mappings) {
            allowed[m[0]][m[1]] = true;
        }
        int n = s.length();
        int k = sub.length();
        for (int start = 0; start + k <= n; start++) {
            boolean ok = true;
            for (int j = 0; j < k && ok; j++) {
                char want = s.charAt(start + j);
                char have = sub.charAt(j);
                ok = have == want || allowed[have][want]; // same letter, or a swap we may make
            }
            if (ok) {
                return true;
            }
        }
        return false;
    }
}
