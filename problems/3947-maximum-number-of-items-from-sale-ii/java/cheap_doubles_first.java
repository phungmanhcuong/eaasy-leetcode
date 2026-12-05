class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int maxF = 0;
        long cheapest = Long.MAX_VALUE;
        for (int[] it : items) {
            maxF = Math.max(maxF, it[0]);
            cheapest = Math.min(cheapest, it[1]);
        }
        int[] withFactor = new int[maxF + 1];
        for (int[] it : items) {
            withFactor[it[0]]++;
        }
        long[] multiples = new long[maxF + 1]; // items whose factor is a multiple of f
        for (int f = 1; f <= maxF; f++) {
            for (int m = f; m <= maxF; m += f) {
                multiples[f] += withFactor[m];
            }
        }
        Integer[] order = new Integer[n];
        for (int i = 0; i < n; i++) {
            order[i] = i;
        }
        Arrays.sort(order, (a, b) -> Integer.compare(items[a][1], items[b][1]));
        long left = budget;
        long total = 0;
        for (int i : order) {
            long price = items[i][1];
            if (price > 2 * cheapest) {
                break; // a 'worth 2' copy here is no better than two cheapest copies
            }
            long free = multiples[items[i][0]] - 1; // other items it can give for free
            long take = Math.min(free, left / price);
            total += 2 * take; // each such copy brings one free copy
            left -= take * price;
            if (take < free) {
                break; // out of money for this price and every higher one
            }
        }
        total += left / cheapest; // the rest at 1 copy each
        return (int) total;
    }
}
