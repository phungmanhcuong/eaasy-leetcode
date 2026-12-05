class MedianFinder {
    private final List<Integer> sorted = new ArrayList<>();

    public MedianFinder() {
    }

    public void addNum(int num) {
        int pos = Collections.binarySearch(sorted, num);
        if (pos < 0) {
            pos = -pos - 1; // not found: binarySearch returns -(insertion point) - 1
        }
        sorted.add(pos, num); // shifts the tail: O(n)
    }

    public double findMedian() {
        int n = sorted.size();
        if (n % 2 == 1) {
            return sorted.get(n / 2);
        }
        return (sorted.get(n / 2 - 1) + sorted.get(n / 2)) / 2.0;
    }
}
