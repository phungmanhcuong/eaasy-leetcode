class Solution {
    public int numTimesAllBlue(int[] flips) {
        int largest = 0;
        int count = 0;
        for (int i = 0; i < flips.length; i++) {
            largest = Math.max(largest, flips[i]);
            if (largest == i + 1) {
                count++; // i + 1 different positions, none beyond i + 1: exactly 1 .. i + 1
            }
        }
        return count;
    }
}
