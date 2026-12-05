class MyCalendarThree {
    private final TreeMap<Integer, Integer> delta = new TreeMap<>(); // time -> change in the number of events

    public MyCalendarThree() {
    }

    public int book(int startTime, int endTime) {
        delta.merge(startTime, 1, Integer::sum);
        delta.merge(endTime, -1, Integer::sum);
        int active = 0;
        int best = 0;
        for (int change : delta.values()) { // sweep in time order
            active += change;
            best = Math.max(best, active);
        }
        return best;
    }
}
