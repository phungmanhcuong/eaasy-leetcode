class UndergroundSystem {
    private final Map<Integer, Object[]> open = new HashMap<>(); // id -> {station, time}
    private final Map<String, long[]> trips = new HashMap<>(); // "start->end" -> {total time, count}

    public UndergroundSystem() {
    }

    public void checkIn(int id, String stationName, int t) {
        open.put(id, new Object[] {stationName, t});
    }

    public void checkOut(int id, String stationName, int t) {
        Object[] in = open.remove(id);
        String key = in[0] + "->" + stationName; // direction matters: A->B is not B->A
        long[] stats = trips.computeIfAbsent(key, k -> new long[2]);
        stats[0] += t - (int) in[1];
        stats[1]++;
    }

    public double getAverageTime(String startStation, String endStation) {
        long[] stats = trips.get(startStation + "->" + endStation);
        return (double) stats[0] / stats[1];
    }
}
