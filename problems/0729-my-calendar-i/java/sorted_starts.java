class MyCalendar {
    private final TreeMap<Integer, Integer> bookings = new TreeMap<>(); // start -> end, disjoint

    public MyCalendar() {
    }

    public boolean book(int startTime, int endTime) {
        Map.Entry<Integer, Integer> before = bookings.floorEntry(startTime); // latest booking starting at or before
        if (before != null && before.getValue() > startTime) {
            return false; // it is still running when the new one starts
        }
        Integer after = bookings.ceilingKey(startTime); // earliest booking starting at or after
        if (after != null && after < endTime) {
            return false; // it starts before the new one ends
        }
        bookings.put(startTime, endTime);
        return true;
    }
}
