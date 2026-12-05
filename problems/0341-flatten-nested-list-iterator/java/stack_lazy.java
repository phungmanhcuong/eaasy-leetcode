class NestedIterator implements Iterator<Integer> {
    private final Deque<Iterator<NestedInteger>> stack = new ArrayDeque<>(); // one iterator per open list
    private Integer nextValue; // the integer found by hasNext, waiting to be returned

    public NestedIterator(List<NestedInteger> nestedList) {
        stack.push(nestedList.iterator());
    }

    @Override
    public Integer next() {
        hasNext(); // make sure nextValue is filled
        Integer res = nextValue;
        nextValue = null;
        return res;
    }

    @Override
    public boolean hasNext() {
        while (nextValue == null && !stack.isEmpty()) {
            Iterator<NestedInteger> top = stack.peek();
            if (!top.hasNext()) {
                stack.pop(); // this list is finished: back to the enclosing one
                continue;
            }
            NestedInteger ni = top.next();
            if (ni.isInteger()) {
                nextValue = ni.getInteger();
            } else {
                stack.push(ni.getList().iterator()); // descend into the inner list
            }
        }
        return nextValue != null;
    }
}
