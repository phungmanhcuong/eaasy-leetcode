class SORTracker {
    // a place is better with a higher score; for equal scores, the alphabetically smaller name is better
    private static int better(String n1, int s1, String n2, int s2) {
        return s1 != s2 ? s2 - s1 : n1.compareTo(n2);
    }

    private final PriorityQueue<Object[]> top = // the best i places seen so far; the worst of them on top
        new PriorityQueue<>((a, b) -> -better((String) a[0], (int) a[1], (String) b[0], (int) b[1]));
    private final PriorityQueue<Object[]> rest = // all other places; the best of them on top
        new PriorityQueue<>((a, b) -> better((String) a[0], (int) a[1], (String) b[0], (int) b[1]));

    public SORTracker() {
    }

    public void add(String name, int score) {
        top.add(new Object[] {name, score});
        rest.add(top.poll()); // top keeps its size; the worst one moves down
    }

    public String get() {
        Object[] next = rest.poll(); // the i-th best place
        top.add(next);
        return (String) next[0];
    }
}
