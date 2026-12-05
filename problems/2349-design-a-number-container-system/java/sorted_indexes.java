class NumberContainers {
    private final Map<Integer, Integer> at = new HashMap<>(); // index -> number
    private final Map<Integer, TreeSet<Integer>> where = new HashMap<>(); // number -> its indexes, sorted

    public NumberContainers() {
    }

    public void change(int index, int number) {
        Integer old = at.put(index, number);
        if (old != null) {
            where.get(old).remove(index); // the index no longer holds the old number
        }
        where.computeIfAbsent(number, k -> new TreeSet<>()).add(index);
    }

    public int find(int number) {
        TreeSet<Integer> set = where.get(number);
        return set == null || set.isEmpty() ? -1 : set.first();
    }
}
