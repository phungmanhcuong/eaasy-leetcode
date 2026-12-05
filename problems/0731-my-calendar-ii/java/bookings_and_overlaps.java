class MyCalendarTwo {
    private final List<int[]> bookings = new ArrayList<>(); // every accepted event
    private final List<int[]> doubles = new ArrayList<>(); // regions covered by two events

    public MyCalendarTwo() {
    }

    public boolean book(int startTime, int endTime) {
        for (int[] d : doubles) {
            if (startTime < d[1] && d[0] < endTime) {
                return false; // would be a third event on a double-booked region
            }
        }
        for (int[] b : bookings) {
            if (startTime < b[1] && b[0] < endTime) {
                // the intersection with an existing event becomes double-booked
                doubles.add(new int[] {Math.max(startTime, b[0]), Math.min(endTime, b[1])});
            }
        }
        bookings.add(new int[] {startTime, endTime});
        return true;
    }
}
