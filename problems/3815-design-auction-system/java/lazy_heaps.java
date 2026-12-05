class AuctionSystem {
    private final Map<Long, Integer> bid = new HashMap<>(); // (user, item) -> current amount
    private final Map<Integer, PriorityQueue<long[]>> heaps = new HashMap<>(); // item -> {amount, user}

    public AuctionSystem() {
    }

    private long key(int user, int item) {
        return (long) user * 100_000 + item;
    }

    public void addBid(int userId, int itemId, int bidAmount) {
        bid.put(key(userId, itemId), bidAmount);
        heaps.computeIfAbsent(itemId, z -> new PriorityQueue<>((a, b) ->
                a[0] != b[0] ? Long.compare(b[0], a[0]) : Long.compare(b[1], a[1]))) // highest amount, then highest user
                .add(new long[] {bidAmount, userId});
    }

    public void updateBid(int userId, int itemId, int newAmount) {
        addBid(userId, itemId, newAmount); // the old heap entry becomes stale
    }

    public void removeBid(int userId, int itemId) {
        bid.remove(key(userId, itemId)); // its heap entries become stale
    }

    public int getHighestBidder(int itemId) {
        PriorityQueue<long[]> h = heaps.get(itemId);
        while (h != null && !h.isEmpty()) {
            long[] top = h.peek();
            Integer now = bid.get(key((int) top[1], itemId));
            if (now != null && now == top[0]) {
                return (int) top[1]; // still up to date
            }
            h.poll(); // stale: drop it
        }
        return -1;
    }
}
