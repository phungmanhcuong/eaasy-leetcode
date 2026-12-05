class TaskManager {
    private final Map<Integer, Integer> priority = new HashMap<>(); // taskId -> current priority
    private final Map<Integer, Integer> owner = new HashMap<>(); // taskId -> userId
    private final PriorityQueue<int[]> heap = new PriorityQueue<>( // highest priority, then highest taskId
            (a, b) -> a[0] != b[0] ? Integer.compare(b[0], a[0]) : Integer.compare(b[1], a[1]));

    public TaskManager(List<List<Integer>> tasks) {
        for (List<Integer> t : tasks) {
            add(t.get(0), t.get(1), t.get(2));
        }
    }

    public void add(int userId, int taskId, int priority) {
        owner.put(taskId, userId);
        this.priority.put(taskId, priority);
        heap.add(new int[] {priority, taskId});
    }

    public void edit(int taskId, int newPriority) {
        priority.put(taskId, newPriority);
        heap.add(new int[] {newPriority, taskId}); // the old entry becomes stale
    }

    public void rmv(int taskId) {
        priority.remove(taskId); // its heap entries become stale
        owner.remove(taskId);
    }

    public int execTop() {
        while (!heap.isEmpty()) {
            int[] top = heap.poll();
            Integer current = priority.get(top[1]);
            if (current != null && current == top[0]) { // still up to date
                int user = owner.get(top[1]);
                rmv(top[1]);
                return user;
            }
        }
        return -1;
    }
}
