class Solution {
    public int smallestRepunitDivByK(int k) {
        if (k % 2 == 0 || k % 5 == 0) {
            return -1; // a number ending in 1 is odd and not a multiple of 5
        }
        int remainder = 0;
        for (int length = 1; length <= k; length++) {
            remainder = (remainder * 10 + 1) % k; // append one more digit 1
            if (remainder == 0) {
                return length;
            }
        }
        return -1; // not reached for k coprime to 10
    }
}
