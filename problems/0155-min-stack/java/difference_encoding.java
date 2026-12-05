class MinStack {
    private final Deque<Long> diffs = new ArrayDeque<>(); // value minus the minimum BEFORE this push
    private long min;

    public MinStack() {
    }

    public void push(int val) {
        if (diffs.isEmpty()) {
            diffs.push(0L);
            min = val;
        } else {
            diffs.push(val - min); // negative exactly when val becomes the new minimum
            min = Math.min(min, val);
        }
    }

    public void pop() {
        long diff = diffs.pop();
        if (diff < 0) {
            min -= diff; // the popped value was the minimum: restore the one before it
        }
    }

    public int top() {
        long diff = diffs.peek();
        return (int) (diff < 0 ? min : min + diff); // a negative entry means: the top is the minimum itself
    }

    public int getMin() {
        return (int) min;
    }
}
