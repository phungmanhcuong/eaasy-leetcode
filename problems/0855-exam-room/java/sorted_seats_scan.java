class ExamRoom {
    private final int n;
    private final TreeSet<Integer> seats = new TreeSet<>(); // occupied seat numbers, ascending

    public ExamRoom(int n) {
        this.n = n;
    }

    public int seat() {
        int choice = 0;
        if (!seats.isEmpty()) {
            int best = seats.first(); // sitting at seat 0: the distance is the whole leading gap
            Integer prev = null;
            for (int s : seats) {
                if (prev != null) {
                    int dist = (s - prev) / 2; // the middle of an inner gap
                    if (dist > best) { // strict: on ties the earlier (lower-numbered) choice stays
                        best = dist;
                        choice = prev + dist;
                    }
                }
                prev = s;
            }
            if (n - 1 - seats.last() > best) {
                choice = n - 1; // the trailing gap also counts in full
            }
        }
        seats.add(choice);
        return choice;
    }

    public void leave(int p) {
        seats.remove(p);
    }
}
