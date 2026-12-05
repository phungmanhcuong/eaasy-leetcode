class FrontMiddleBackQueue {
    private final List<Integer> items = new ArrayList<>();

    public FrontMiddleBackQueue() {
    }

    public void pushFront(int val) {
        items.add(0, val);
    }

    public void pushMiddle(int val) {
        items.add(items.size() / 2, val); // with an even count, the new value goes in the exact middle
    }

    public void pushBack(int val) {
        items.add(val);
    }

    public int popFront() {
        return items.isEmpty() ? -1 : items.remove(0);
    }

    public int popMiddle() {
        return items.isEmpty() ? -1 : items.remove((items.size() - 1) / 2); // the left one of two middles
    }

    public int popBack() {
        return items.isEmpty() ? -1 : items.remove(items.size() - 1);
    }
}
