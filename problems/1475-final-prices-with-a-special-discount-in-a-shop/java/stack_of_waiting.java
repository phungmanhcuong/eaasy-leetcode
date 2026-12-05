class Solution {
    public int[] finalPrices(int[] prices) {
        int[] res = prices.clone();
        Deque<Integer> waiting = new ArrayDeque<>(); // items that have not found their discount yet
        for (int i = 0; i < prices.length; i++) {
            while (!waiting.isEmpty() && prices[waiting.peek()] >= prices[i]) {
                int j = waiting.pop();
                res[j] -= prices[i]; // item i is the first later item that is not more expensive
            }
            waiting.push(i);
        }
        return res;
    }
}
