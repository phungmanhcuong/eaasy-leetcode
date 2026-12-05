class MinStack {
    private final Deque<Integer> values = new ArrayDeque<>();
    private final Deque<Integer> minima = new ArrayDeque<>(); // non-increasing from bottom to top

    public MinStack() {
    }

    public void push(int val) {
        values.push(val);
        if (minima.isEmpty() || val <= minima.peek()) { // <=: a second copy of the minimum is recorded too
            minima.push(val);
        }
    }

    public void pop() {
        int val = values.pop();
        if (val == minima.peek()) { // int against Integer: compared by value
            minima.pop();
        }
    }

    public int top() {
        return values.peek();
    }

    public int getMin() {
        return minima.peek();
    }
}
