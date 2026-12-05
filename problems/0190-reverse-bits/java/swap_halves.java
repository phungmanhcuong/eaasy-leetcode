class Solution {
    public int reverseBits(int n) {
        n = (n >>> 16) | (n << 16); // swap the two 16-bit halves
        n = ((n & 0xff00ff00) >>> 8) | ((n & 0x00ff00ff) << 8); // swap bytes inside each half
        n = ((n & 0xf0f0f0f0) >>> 4) | ((n & 0x0f0f0f0f) << 4); // swap nibbles inside each byte
        n = ((n & 0xcccccccc) >>> 2) | ((n & 0x33333333) << 2); // swap pairs inside each nibble
        n = ((n & 0xaaaaaaaa) >>> 1) | ((n & 0x55555555) << 1); // swap the two bits of each pair
        return n;
    }
}
