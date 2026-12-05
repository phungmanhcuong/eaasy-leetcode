class Solution {
    public int minHeightShelves(int[][] books, int shelfWidth) {
        int n = books.length;
        int[] best = new int[n + 1]; // best[i]: smallest total height for the first i books
        for (int i = 1; i <= n; i++) {
            best[i] = Integer.MAX_VALUE;
            int width = 0;
            int tallest = 0;
            for (int j = i; j >= 1; j--) { // the last shelf holds books j..i
                width += books[j - 1][0];
                if (width > shelfWidth) {
                    break;
                }
                tallest = Math.max(tallest, books[j - 1][1]);
                best[i] = Math.min(best[i], best[j - 1] + tallest);
            }
        }
        return best[n];
    }
}
