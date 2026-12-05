class EventManager {
    private final Map<Integer, Integer> priority = new HashMap<>(); // active events only
    private final PriorityQueue<int[]> heap = new PriorityQueue<>((a, b) ->
            a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(a[1], b[1])); // highest priority, then smallest id

    public EventManager(int[][] events) {
        for (int[] e : events) {
            priority.put(e[0], e[1]);
            heap.add(new int[] {e[1], e[0]});
        }
    }

    public void updatePriority(int eventId, int newPriority) {
        priority.put(eventId, newPriority);
        heap.add(new int[] {newPriority, eventId}); // the old entry becomes stale
    }

    public int pollHighest() {
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            Integer now = priority.get(top[1]);
            if (now != null && now == top[0]) {
                priority.remove(top[1]); // no longer active
                return top[1];
            }
        }
        return -1;
    }
}
