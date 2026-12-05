class Solution {
    public int minSensors(int n, int m, int k) {
        int side = 2 * k + 1; // one sensor covers a side x side square
        return ((n + side - 1) / side) * ((m + side - 1) / side);
    }
}
