class BusBooking {
    private final Map<String, Integer> cost = new HashMap<>(); // booked seat -> what it cost when booked
    private long total;

    public BusBooking(int n) {
    }

    public void toggle(String seat) {
        Integer paid = cost.remove(seat);
        if (paid != null) {
            total -= paid; // freeing removes its cost
            return;
        }
        char letter = seat.charAt(0);
        String row = seat.substring(1);
        int c = 1;
        if (letter == 'A' && cost.containsKey("B" + row)) {
            c = 3; // window seat next to a booked middle seat
        } else if (letter == 'D' && cost.containsKey("C" + row)) {
            c = 3;
        }
        cost.put(seat, c);
        total += c;
    }

    public int getTotalTime() {
        return (int) total;
    }

    public int getMinTime() {
        return cost.size(); // book windows before middles: every seat costs 1
    }
}
