class RandomizedSet {
    private final List<Integer> values = new ArrayList<>(); // the elements, in no particular order
    private final Map<Integer, Integer> indexOf = new HashMap<>(); // value -> its position in `values`
    private final Random random = new Random();

    public RandomizedSet() {
    }

    public boolean insert(int val) {
        if (indexOf.containsKey(val)) {
            return false;
        }
        indexOf.put(val, values.size());
        values.add(val);
        return true;
    }

    public boolean remove(int val) {
        Integer i = indexOf.remove(val);
        if (i == null) {
            return false;
        }
        int last = values.remove(values.size() - 1); // removing the last cell is O(1)
        if (i < values.size()) { // val was not the last element: the last one fills its place
            values.set(i, last);
            indexOf.put(last, i);
        }
        return true;
    }

    public int getRandom() {
        return values.get(random.nextInt(values.size()));
    }
}
