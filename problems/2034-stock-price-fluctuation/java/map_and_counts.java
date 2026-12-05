class StockPrice {
    private final Map<Integer, Integer> priceAt = new HashMap<>(); // timestamp -> price
    private final TreeMap<Integer, Integer> count = new TreeMap<>(); // price -> how many timestamps have it
    private int latest = 0;

    public StockPrice() {
    }

    public void update(int timestamp, int price) {
        Integer old = priceAt.put(timestamp, price);
        if (old != null) { // a correction: the old price no longer exists at this time
            if (count.merge(old, -1, Integer::sum) == 0) {
                count.remove(old);
            }
        }
        count.merge(price, 1, Integer::sum);
        latest = Math.max(latest, timestamp);
    }

    public int current() {
        return priceAt.get(latest);
    }

    public int maximum() {
        return count.lastKey();
    }

    public int minimum() {
        return count.firstKey();
    }
}
