class Solution {
    public int heightChecker(int[] heights) {
        int[] count = new int[101];
        for (int h : heights) {
            count[h]++;
        }
        int mismatches = 0;
        int expected = 1; // the height that the sorted line has at the current position
        for (int h : heights) {
            while (count[expected] == 0) {
                expected++;
            }
            if (h != expected) {
                mismatches++;
            }
            count[expected]--; // one position of the sorted line is used up
        }
        return mismatches;
    }
}
