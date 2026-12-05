class Solution {
    public int minChanges(int n, int k) {
        if ((n & k) != k) {
            return -1; // k needs a 1 bit that n does not have
        }
        return Integer.bitCount(n ^ k); // each differing bit is a 1 in n to turn off
    }
}
