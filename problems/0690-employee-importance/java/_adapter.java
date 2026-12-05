class Adapter {
    /** args: [employees as [id, importance, [subordinate ids]], id]. */
    static Object run(List<Object> args) {
        List<Employee> employees = new ArrayList<>();
        for (Object o : (List<?>) args.get(0)) {
            List<?> row = (List<?>) o;
            Employee e = new Employee();
            e.id = ((Number) row.get(0)).intValue();
            e.importance = ((Number) row.get(1)).intValue();
            e.subordinates = new ArrayList<>();
            for (Object s : (List<?>) row.get(2)) {
                e.subordinates.add(((Number) s).intValue());
            }
            employees.add(e);
        }
        return new Solution().getImportance(employees, ((Number) args.get(1)).intValue());
    }
}
