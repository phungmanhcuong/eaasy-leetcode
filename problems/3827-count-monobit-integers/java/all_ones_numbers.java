class Solution {
    public int countMonobit(int n) {
        int count = 1; // 0 is all zeros
        for (int v = 1; v <= n; v = v * 2 + 1) {
            count++; // 1, 3, 7, 15, ...: all ones
        }
        return count;
    }
}
