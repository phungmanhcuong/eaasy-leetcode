class Solution {
    public int distinctIntegers(int n) {
        return n == 1 ? 1 : n - 1; // every number from 2 to n appears
    }
}
