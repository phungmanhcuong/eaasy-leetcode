class MyStack {
    private final Queue<Integer> queue = new LinkedList<>(); // front of the queue = top of the stack

    public MyStack() {
    }

    public void push(int x) {
        queue.add(x);
        for (int i = queue.size() - 1; i > 0; i--) {
            queue.add(queue.remove()); // move everything that was there before behind the new element
        }
    }

    public int pop() {
        return queue.remove();
    }

    public int top() {
        return queue.peek();
    }

    public boolean empty() {
        return queue.isEmpty();
    }
}
