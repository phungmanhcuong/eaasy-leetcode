class Solution {
    public long numOfSubsequences(String s) {
        long totalT = 0;
        for (char c : s.toCharArray()) {
            if (c == 'T') {
                totalT++;
            }
        }
        long l = 0;
        long lc = 0;
        long lct = 0;
        long ct = 0; // 'CT' pairs, counted from the right
        long bestC = 0; // best (L before) * (T after) for an inserted 'C'
        long tAfter = totalT;
        for (char c : s.toCharArray()) {
            bestC = Math.max(bestC, l * tAfter); // insert a 'C' just before this letter
            if (c == 'L') {
                l++;
            } else if (c == 'C') {
                lc += l;
                ct += tAfter; // T's after this C
            } else if (c == 'T') {
                lct += lc;
                tAfter--;
            }
        }
        bestC = Math.max(bestC, l * tAfter); // or at the very end
        long gain = Math.max(Math.max(ct, lc), bestC); // 'L' at the start, 'T' at the end, or the best 'C'
        return lct + gain;
    }
}
