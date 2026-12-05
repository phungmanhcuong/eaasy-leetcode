class PeekingIterator implements Iterator<Integer> {
    private final Iterator<Integer> iterator;
    private Integer buffered; // the element that next() will return
    private boolean hasBuffered;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
        advance();
    }

    /** Returns the next element without consuming it. */
    public Integer peek() {
        return buffered;
    }

    @Override
    public Integer next() {
        Integer res = buffered;
        advance();
        return res;
    }

    @Override
    public boolean hasNext() {
        return hasBuffered;
    }

    private void advance() {
        hasBuffered = iterator.hasNext();
        buffered = hasBuffered ? iterator.next() : null;
    }
}
