class MyCalendarTwo {
    private final TreeMap<Integer, Integer> delta = new TreeMap<>(); // time -> change in the number of events

    public MyCalendarTwo() {
    }

    public boolean book(int startTime, int endTime) {
        delta.merge(startTime, 1, Integer::sum);
        delta.merge(endTime, -1, Integer::sum);
        int active = 0;
        for (int change : delta.values()) { // sweep in time order
            active += change;
            if (active >= 3) {
                // undo the tentative booking
                delta.merge(startTime, -1, Integer::sum);
                delta.merge(endTime, 1, Integer::sum);
                return false;
            }
        }
        return true;
    }
}
