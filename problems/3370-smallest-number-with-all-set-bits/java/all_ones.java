class Solution {
    public int smallestNumber(int n) {
        int bits = 32 - Integer.numberOfLeadingZeros(n); // how many bits n has
        return (1 << bits) - 1; // that many 1s
    }
}
