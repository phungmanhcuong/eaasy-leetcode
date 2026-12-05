class Solution {
    public char findKthBit(int n, int k) {
        boolean inverted = false;
        while (n > 1) {
            int mid = 1 << (n - 1); // S_n = S_(n-1) + "1" + reverse(invert(S_(n-1)))
            if (k == mid) {
                return inverted ? '0' : '1';
            }
            if (k > mid) {
                k = 2 * mid - k; // the mirror position in the left half
                inverted = !inverted; // ... whose bit is inverted
            }
            n--;
        }
        return inverted ? '1' : '0'; // S_1 = "0"
    }
}
