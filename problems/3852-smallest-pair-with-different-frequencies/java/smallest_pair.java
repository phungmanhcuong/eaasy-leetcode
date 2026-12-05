class Solution {
    public int[] minDistinctFreqPair(int[] nums) {
        int[] count = new int[101];
        for (int x : nums) {
            count[x]++;
        }
        for (int x = 1; x <= 100; x++) {
            if (count[x] == 0) {
                continue;
            }
            for (int y = x + 1; y <= 100; y++) {
                if (count[y] > 0 && count[y] != count[x]) {
                    return new int[] {x, y}; // smallest x, then smallest y
                }
            }
        }
        return new int[] {-1, -1};
    }
}
