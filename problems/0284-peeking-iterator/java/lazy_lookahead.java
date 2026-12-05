class PeekingIterator implements Iterator<Integer> {
    private final Iterator<Integer> iterator;
    private Integer peeked; // filled only after a call to peek()
    private boolean hasPeeked;

    public PeekingIterator(Iterator<Integer> iterator) {
        this.iterator = iterator;
    }

    /** Returns the next element without consuming it. */
    public Integer peek() {
        if (!hasPeeked) {
            peeked = iterator.next(); // take it from the source now and keep it for the next call of next()
            hasPeeked = true;
        }
        return peeked;
    }

    @Override
    public Integer next() {
        if (!hasPeeked) {
            return iterator.next();
        }
        hasPeeked = false;
        Integer res = peeked;
        peeked = null;
        return res;
    }

    @Override
    public boolean hasNext() {
        return hasPeeked || iterator.hasNext();
    }
}
