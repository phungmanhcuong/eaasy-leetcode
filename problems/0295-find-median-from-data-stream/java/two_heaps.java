class MedianFinder {
    private final PriorityQueue<Integer> low = new PriorityQueue<>(Collections.reverseOrder()); // smaller half, largest on top
    private final PriorityQueue<Integer> high = new PriorityQueue<>(); // larger half, smallest on top

    public MedianFinder() {
    }

    public void addNum(int num) {
        low.add(num); // 1. into the lower half ...
        high.add(low.poll()); // 2. ... and its largest value moves up: now every low <= every high
        if (high.size() > low.size()) {
            low.add(high.poll()); // 3. keep the sizes equal, or low one larger
        }
    }

    public double findMedian() {
        if (low.size() > high.size()) {
            return low.peek();
        }
        return (low.peek() + high.peek()) / 2.0;
    }
}
