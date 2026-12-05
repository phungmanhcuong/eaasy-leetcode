class Solution {
    public int findLatestStep(int[] arr, int m) {
        int n = arr.length;
        int[] len = new int[n + 2]; // len[i]: length of the run of ones that has i as one of its ends
        int groupsOfM = 0;
        int last = -1;
        for (int step = 1; step <= n; step++) {
            int i = arr[step - 1];
            int left = len[i - 1];
            int right = len[i + 1];
            if (left == m) {
                groupsOfM--; // the left run is about to grow
            }
            if (right == m) {
                groupsOfM--;
            }
            int total = left + 1 + right;
            len[i - left] = total; // only the two ends need the new length
            len[i + right] = total;
            if (total == m) {
                groupsOfM++;
            }
            if (groupsOfM > 0) {
                last = step;
            }
        }
        return last;
    }
}
