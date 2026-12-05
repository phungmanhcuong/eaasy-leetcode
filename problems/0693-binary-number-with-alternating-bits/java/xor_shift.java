class Solution {
    public boolean hasAlternatingBits(int n) {
        int x = n ^ (n >> 1); // each bit of x says whether two neighbouring bits of n differ
        return (x & (x + 1)) == 0; // all ones exactly when adding 1 clears every bit
    }
}
