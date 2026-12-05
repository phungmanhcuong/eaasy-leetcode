class StockSpanner {
    private final Deque<int[]> stack = new ArrayDeque<>(); // {price, span}; prices strictly decrease towards the top

    public StockSpanner() {
    }

    public int next(int price) {
        int span = 1;
        while (!stack.isEmpty() && stack.peek()[0] <= price) {
            span += stack.pop()[1]; // those days, and everything they had absorbed, belong to today's span
        }
        stack.push(new int[] {price, span});
        return span;
    }
}
