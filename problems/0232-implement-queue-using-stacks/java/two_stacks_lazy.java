class MyQueue {
    private final Deque<Integer> in = new ArrayDeque<>(); // receives pushes; newest on top
    private final Deque<Integer> out = new ArrayDeque<>(); // serves pops; oldest on top

    public MyQueue() {
    }

    public void push(int x) {
        in.push(x);
    }

    public int pop() {
        refill();
        return out.pop();
    }

    public int peek() {
        refill();
        return out.peek();
    }

    public boolean empty() {
        return in.isEmpty() && out.isEmpty();
    }

    /** Moves everything across only when the out-stack has run dry; the move reverses the order. */
    private void refill() {
        if (out.isEmpty()) {
            while (!in.isEmpty()) {
                out.push(in.pop());
            }
        }
    }
}
