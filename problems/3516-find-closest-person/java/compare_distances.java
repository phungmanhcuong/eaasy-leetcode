class Solution {
    public int findClosest(int x, int y, int z) {
        int a = Math.abs(x - z);
        int b = Math.abs(y - z);
        return a < b ? 1 : b < a ? 2 : 0; // same speed: the shorter distance wins
    }
}
