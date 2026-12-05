class SeatManager {
    private final PriorityQueue<Integer> returned = new PriorityQueue<>(); // seats given back, smallest on top
    private int next = 1; // seats from here on were never handed out

    public SeatManager(int n) {
    }

    public int reserve() {
        if (!returned.isEmpty() && returned.peek() < next) {
            return returned.poll(); // a returned seat is always smaller than `next`
        }
        return next++;
    }

    public void unreserve(int seatNumber) {
        returned.add(seatNumber);
    }
}
