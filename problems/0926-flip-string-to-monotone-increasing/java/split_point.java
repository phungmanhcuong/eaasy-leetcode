class Solution {
    public int minFlipsMonoIncr(String s) {
        int zerosRight = 0;
        for (char c : s.toCharArray()) {
            if (c == '0') {
                zerosRight++;
            }
        }
        int onesLeft = 0;
        int best = zerosRight; // split before the first character: everything becomes 1
        for (char c : s.toCharArray()) {
            if (c == '1') {
                onesLeft++;
            } else {
                zerosRight--;
            }
            best = Math.min(best, onesLeft + zerosRight); // zeros up to here, ones after
        }
        return best;
    }
}
