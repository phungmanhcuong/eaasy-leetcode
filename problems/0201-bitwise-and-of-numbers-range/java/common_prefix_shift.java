class Solution {
    public int rangeBitwiseAnd(int left, int right) {
        int shift = 0;
        while (left != right) { // drop low bits until only the common leading bits are left
            left >>= 1;
            right >>= 1;
            shift++;
        }
        return left << shift; // the common prefix, with zeros below it
    }
}
