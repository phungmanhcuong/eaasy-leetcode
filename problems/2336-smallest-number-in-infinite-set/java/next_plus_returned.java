class SmallestInfiniteSet {
    private int next = 1; // every number >= next is still in the set
    private final PriorityQueue<Integer> returned = new PriorityQueue<>(); // numbers < next that came back
    private final Set<Integer> inHeap = new HashSet<>();

    public SmallestInfiniteSet() {
    }

    public int popSmallest() {
        if (!returned.isEmpty()) {
            int x = returned.poll(); // a returned number is smaller than next
            inHeap.remove(x);
            return x;
        }
        return next++;
    }

    public void addBack(int num) {
        if (num < next && inHeap.add(num)) { // only numbers that were taken out, and only once
            returned.add(num);
        }
    }
}
