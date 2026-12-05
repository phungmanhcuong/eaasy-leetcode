class NestedIterator implements Iterator<Integer> {
    private final List<Integer> values = new ArrayList<>();
    private int pos = 0;

    public NestedIterator(List<NestedInteger> nestedList) {
        collect(nestedList);
    }

    private void collect(List<NestedInteger> list) {
        for (NestedInteger ni : list) {
            if (ni.isInteger()) {
                values.add(ni.getInteger());
            } else {
                collect(ni.getList());
            }
        }
    }

    @Override
    public Integer next() {
        return values.get(pos++);
    }

    @Override
    public boolean hasNext() {
        return pos < values.size();
    }
}
