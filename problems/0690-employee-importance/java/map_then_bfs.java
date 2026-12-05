class Solution {
    public int getImportance(List<Employee> employees, int id) {
        Map<Integer, Employee> byId = new HashMap<>();
        for (Employee e : employees) {
            byId.put(e.id, e);
        }
        int sum = 0;
        Deque<Integer> queue = new ArrayDeque<>();
        queue.add(id);
        while (!queue.isEmpty()) {
            Employee e = byId.get(queue.poll());
            sum += e.importance;
            queue.addAll(e.subordinates); // each employee has one manager: nobody is queued twice
        }
        return sum;
    }
}
