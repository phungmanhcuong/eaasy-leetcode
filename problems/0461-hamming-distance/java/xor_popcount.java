class Solution {
    public int hammingDistance(int x, int y) {
        int diff = x ^ y; // a 1 exactly where the two numbers differ
        int count = 0;
        while (diff != 0) {
            diff &= diff - 1; // clear the lowest set bit
            count++;
        }
        return count;
    }
}
