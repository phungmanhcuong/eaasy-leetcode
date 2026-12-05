class Solution {
    public int longestDecomposition(String text) {
        int lo = 0;
        int hi = text.length(); // the undecided part is text[lo, hi)
        int chunks = 0;
        while (lo < hi) {
            boolean matched = false;
            for (int len = 1; 2 * len <= hi - lo; len++) {
                if (text.regionMatches(lo, text, hi - len, len)) {
                    chunks += 2; // the shortest matching pair of outer chunks
                    lo += len;
                    hi -= len;
                    matched = true;
                    break;
                }
            }
            if (!matched) {
                chunks++; // what is left is the middle chunk
                break;
            }
        }
        return chunks;
    }
}
