class Solution {
    public int partitionString(String s) {
        int parts = 1;
        int seen = 0; // letters of the current part, as bits
        for (char c : s.toCharArray()) {
            int bit = 1 << (c - 'a');
            if ((seen & bit) != 0) {
                parts++; // this letter would repeat: start a new part here
                seen = 0;
            }
            seen |= bit;
        }
        return parts;
    }
}
