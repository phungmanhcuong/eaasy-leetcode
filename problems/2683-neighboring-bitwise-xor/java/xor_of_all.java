class Solution {
    public boolean doesValidArrayExist(int[] derived) {
        int x = 0;
        for (int d : derived) {
            x ^= d; // every original value is used twice, so a real array gives 0
        }
        return x == 0;
    }
}
