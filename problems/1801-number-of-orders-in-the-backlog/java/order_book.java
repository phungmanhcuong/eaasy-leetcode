class Solution {
    public int getNumberOfBacklogOrders(int[][] orders) {
        PriorityQueue<long[]> buys = new PriorityQueue<>((a, b) -> Long.compare(b[0], a[0])); // highest price first
        PriorityQueue<long[]> sells = new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0])); // lowest price first
        for (int[] o : orders) {
            long price = o[0];
            long amount = o[1];
            boolean isBuy = o[2] == 0;
            PriorityQueue<long[]> other = isBuy ? sells : buys;
            while (amount > 0 && !other.isEmpty()
                    && (isBuy ? other.peek()[0] <= price : other.peek()[0] >= price)) { // prices match
                long[] best = other.peek();
                long trade = Math.min(amount, best[1]);
                amount -= trade;
                best[1] -= trade;
                if (best[1] == 0) {
                    other.poll();
                }
            }
            if (amount > 0) {
                (isBuy ? buys : sells).add(new long[] {price, amount}); // the rest waits in the backlog
            }
        }
        long total = 0;
        for (long[] b : buys) {
            total += b[1];
        }
        for (long[] s : sells) {
            total += s[1];
        }
        return (int) (total % 1_000_000_007);
    }
}
