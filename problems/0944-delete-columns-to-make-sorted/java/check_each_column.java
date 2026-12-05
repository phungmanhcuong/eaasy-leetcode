class Solution {
    public int minDeletionSize(String[] strs) {
        int deletions = 0;
        for (int c = 0; c < strs[0].length(); c++) {
            for (int r = 1; r < strs.length; r++) {
                if (strs[r - 1].charAt(c) > strs[r].charAt(c)) {
                    deletions++; // this column is not sorted top to bottom
                    break;
                }
            }
        }
        return deletions;
    }
}
