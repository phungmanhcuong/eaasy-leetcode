class Solution {
    public List<Boolean> transformStr(String s, String[] strs) {
        int n = s.length();
        int[] zerosS = new int[n + 1]; // 0s in s[0 .. i - 1]
        for (int i = 0; i < n; i++) {
            zerosS[i + 1] = zerosS[i] + (s.charAt(i) == '0' ? 1 : 0);
        }
        int onesS = n - zerosS[n];
        List<Boolean> res = new ArrayList<>();
        for (String t : strs) {
            int fixedOnes = 0;
            int marks = 0;
            for (char c : t.toCharArray()) {
                if (c == '1') {
                    fixedOnes++;
                } else if (c == '?') {
                    marks++;
                }
            }
            int needOnes = onesS - fixedOnes; // how many ? must become 1
            if (needOnes < 0 || needOnes > marks) {
                res.add(false);
                continue;
            }
            int zerosFromMarks = marks - needOnes; // the first ones become 0, the last ones 1
            int zeros = 0;
            int marksSeen = 0;
            boolean ok = true;
            for (int i = 0; i < n && ok; i++) {
                char c = t.charAt(i);
                if (c == '0' || (c == '?' && marksSeen++ < zerosFromMarks)) {
                    zeros++;
                }
                ok = zeros >= zerosS[i + 1]; // 0s can only have moved left
            }
            res.add(ok);
        }
        return res;
    }
}
