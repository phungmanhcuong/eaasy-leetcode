class Solution {
    public int hammingWeight(int n) {
        n = (n & 0x55555555) + ((n >>> 1) & 0x55555555); // each 2-bit field holds the count of its two bits
        n = (n & 0x33333333) + ((n >>> 2) & 0x33333333); // each 4-bit field holds the count of its four bits
        n = (n & 0x0f0f0f0f) + ((n >>> 4) & 0x0f0f0f0f); // bytes
        n = (n & 0x00ff00ff) + ((n >>> 8) & 0x00ff00ff); // 16-bit halves
        return (n & 0x0000ffff) + (n >>> 16);
    }
}
