class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] count = new int[n + 1]; // count[c]: papers with exactly c citations; count[n]: with n or more
        for (int c : citations) {
            count[Math.min(c, n)]++;
        }
        int papers = 0; // papers with at least h citations
        for (int h = n; h > 0; h--) {
            papers += count[h];
            if (papers >= h) {
                return h; // the largest h for which h papers have h or more citations
            }
        }
        return 0;
    }
}
