class Solution {
    public int minFlips(String s) {
        int n = s.length();
        int ones = 0;
        for (char c : s.toCharArray()) {
            if (c == '1') {
                ones++;
            }
        }
        int best = Math.max(ones - 1, 0); // keep at most one 1
        best = Math.min(best, n - ones); // all 1s
        if (n >= 2) { // 1, then only 0s, then 1
            int middleOnes = ones - (s.charAt(0) == '1' ? 1 : 0) - (s.charAt(n - 1) == '1' ? 1 : 0);
            int ends = (s.charAt(0) == '0' ? 1 : 0) + (s.charAt(n - 1) == '0' ? 1 : 0);
            best = Math.min(best, ends + middleOnes);
        }
        return best;
    }
}
