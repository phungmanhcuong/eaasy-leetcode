class Solution {
    public boolean validUtf8(int[] data) {
        int pending = 0; // continuation bytes still expected for the current character
        for (int value : data) {
            int b = value & 0xFF; // only the lowest 8 bits are data
            if (pending > 0) {
                if ((b >> 6) != 0b10) {
                    return false; // a continuation byte must look like 10xxxxxx
                }
                pending--;
            } else if ((b >> 7) == 0) {
                pending = 0; // 0xxxxxxx: a 1-byte character
            } else if ((b >> 5) == 0b110) {
                pending = 1; // 110xxxxx: one more byte follows
            } else if ((b >> 4) == 0b1110) {
                pending = 2;
            } else if ((b >> 3) == 0b11110) {
                pending = 3;
            } else {
                return false; // 10xxxxxx as a first byte, or 11111xxx
            }
        }
        return pending == 0; // the last character must be complete
    }
}
