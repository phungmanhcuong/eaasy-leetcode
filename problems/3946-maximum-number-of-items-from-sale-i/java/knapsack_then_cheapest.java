class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int maxF = 0;
        int cheapest = Integer.MAX_VALUE;
        for (int[] it : items) {
            maxF = Math.max(maxF, it[0]);
            cheapest = Math.min(cheapest, it[1]);
        }
        int[] withFactor = new int[maxF + 1];
        for (int[] it : items) {
            withFactor[it[0]]++;
        }
        int[] dividesCount = new int[maxF + 1]; // items whose factor is a multiple of f
        for (int f = 1; f <= maxF; f++) {
            for (int m = f; m <= maxF; m += f) {
                dividesCount[f] += withFactor[m];
            }
        }
        int[] best = new int[budget + 1]; // best value of first copies costing exactly c
        Arrays.fill(best, -1);
        best[0] = 0;
        for (int[] it : items) {
            int value = 1 + dividesCount[it[0]] - 1; // the copy itself, plus one free copy of every other multiple
            for (int c = budget; c >= it[1]; c--) {
                if (best[c - it[1]] >= 0) {
                    best[c] = Math.max(best[c], best[c - it[1]] + value);
                }
            }
        }
        int answer = 0;
        for (int c = 0; c <= budget; c++) {
            if (best[c] >= 0) {
                answer = Math.max(answer, best[c] + (budget - c) / cheapest); // spend the rest on the cheapest item
            }
        }
        return answer;
    }
}
