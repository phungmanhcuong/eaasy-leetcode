class MyCalendar {
    private final List<int[]> bookings = new ArrayList<>();

    public MyCalendar() {
    }

    public boolean book(int startTime, int endTime) {
        for (int[] b : bookings) {
            if (startTime < b[1] && b[0] < endTime) { // two half-open intervals overlap
                return false;
            }
        }
        bookings.add(new int[] {startTime, endTime});
        return true;
    }
}
