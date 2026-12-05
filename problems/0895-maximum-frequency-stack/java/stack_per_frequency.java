class FreqStack {
    private final Map<Integer, Integer> count = new HashMap<>(); // value -> copies currently in the stack
    private final List<Deque<Integer>> levels = new ArrayList<>(); // levels.get(f - 1): values pushed for the f-th time

    public FreqStack() {
    }

    public void push(int val) {
        int f = count.merge(val, 1, Integer::sum);
        if (f > levels.size()) {
            levels.add(new ArrayDeque<>());
        }
        levels.get(f - 1).push(val); // this copy lives on level f
    }

    public int pop() {
        Deque<Integer> top = levels.get(levels.size() - 1); // the highest frequency present
        int val = top.pop(); // the most recent value that reached it
        if (top.isEmpty()) {
            levels.remove(levels.size() - 1);
        }
        count.merge(val, -1, Integer::sum);
        return val;
    }
}
