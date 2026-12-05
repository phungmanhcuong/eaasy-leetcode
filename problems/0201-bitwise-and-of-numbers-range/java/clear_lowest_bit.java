class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        while (right > left) {
            right &= right - 1; // remove the lowest set bit: some number in the range has a 0 there
        }
        return right;
    }
}
