class Solution {
    private final Map<Integer, Employee> byId = new HashMap<>();

    public int getImportance(List<Employee> employees, int id) {
        for (Employee e : employees) {
            byId.put(e.id, e);
        }
        return total(id);
    }

    /** Importance of this employee and of everyone below. */
    private int total(int id) {
        Employee e = byId.get(id);
        int sum = e.importance;
        for (int sub : e.subordinates) {
            sum += total(sub);
        }
        return sum;
    }
}
