class MyQueue {
    private final Deque<Integer> stack = new ArrayDeque<>(); // always in queue order: oldest on top
    private final Deque<Integer> helper = new ArrayDeque<>();

    public MyQueue() {
    }

    public void push(int x) {
        while (!stack.isEmpty()) {
            helper.push(stack.pop()); // lift everything off
        }
        stack.push(x); // the new element goes to the bottom
        while (!helper.isEmpty()) {
            stack.push(helper.pop()); // and everything back on top of it
        }
    }

    public int pop() {
        return stack.pop();
    }

    public int peek() {
        return stack.peek();
    }

    public boolean empty() {
        return stack.isEmpty();
    }
}
