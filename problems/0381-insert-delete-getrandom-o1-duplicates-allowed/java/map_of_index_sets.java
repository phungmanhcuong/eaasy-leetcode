class RandomizedCollection {
    private final List<Integer> values = new ArrayList<>(); // every copy, in no particular order
    private final Map<Integer, Set<Integer>> indices = new HashMap<>(); // value -> positions of its copies
    private final Random random = new Random();

    public RandomizedCollection() {
    }

    public boolean insert(int val) {
        Set<Integer> set = indices.computeIfAbsent(val, k -> new LinkedHashSet<>()); // linked: the first element is found in O(1)
        set.add(values.size());
        values.add(val);
        return set.size() == 1; // true when val was not present before
    }

    public boolean remove(int val) {
        Set<Integer> set = indices.get(val);
        if (set == null) {
            return false;
        }
        int hole = set.iterator().next(); // any position holding val
        set.remove(hole);
        int lastIndex = values.size() - 1;
        int last = values.get(lastIndex);
        // move the last element into the hole; the order of these steps also covers val == last
        values.set(hole, last);
        Set<Integer> lastSet = indices.get(last);
        lastSet.add(hole);
        lastSet.remove(lastIndex);
        values.remove(lastIndex);
        if (set.isEmpty()) {
            indices.remove(val);
        }
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size())); // every copy has its own cell: weights come for free
    }
}
