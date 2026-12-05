class FreqStack {
    private final Map<Integer, Integer> count = new HashMap<>();
    // entries {frequency at the time of the push, push time, value}: highest frequency first, then the latest push
    private final PriorityQueue<int[]> heap = new PriorityQueue<>(
            (a, b) -> a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1]));
    private int time = 0;

    public FreqStack() {
    }

    public void push(int val) {
        int f = count.merge(val, 1, Integer::sum);
        heap.add(new int[] {f, time++, val});
    }

    public int pop() {
        int val = heap.poll()[2];
        count.merge(val, -1, Integer::sum);
        return val;
    }
}
