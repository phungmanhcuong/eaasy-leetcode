class DinnerPlates {
    private final int capacity;
    private final List<Deque<Integer>> stacks = new ArrayList<>();
    private final PriorityQueue<Integer> open = new PriorityQueue<>(); // indices that may have room (may be stale)

    public DinnerPlates(int capacity) {
        this.capacity = capacity;
    }

    public void push(int val) {
        // discard stale entries: stacks that were trimmed away or are full again
        while (!open.isEmpty() && (open.peek() >= stacks.size() || stacks.get(open.peek()).size() == capacity)) {
            open.poll();
        }
        if (open.isEmpty()) {
            open.add(stacks.size());
            stacks.add(new ArrayDeque<>());
        }
        stacks.get(open.peek()).push(val); // the leftmost stack with room
    }

    public int pop() {
        while (!stacks.isEmpty() && stacks.get(stacks.size() - 1).isEmpty()) {
            stacks.remove(stacks.size() - 1); // trim empty stacks at the right end
        }
        return popAtStack(stacks.size() - 1);
    }

    public int popAtStack(int index) {
        if (index < 0 || index >= stacks.size() || stacks.get(index).isEmpty()) {
            return -1;
        }
        open.add(index); // this stack has room now
        return stacks.get(index).pop();
    }
}
