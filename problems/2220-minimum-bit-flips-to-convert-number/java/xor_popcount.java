class Solution {
    public int minBitFlips(int start, int goal) {
        return Integer.bitCount(start ^ goal); // 1 wherever the two numbers differ
    }
}
