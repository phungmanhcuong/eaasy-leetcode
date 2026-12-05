class FrequencyTracker {
    private final Map<Integer, Integer> count = new HashMap<>(); // number -> how often it is there
    private final Map<Integer, Integer> withFreq = new HashMap<>(); // frequency -> how many numbers have it

    public FrequencyTracker() {
    }

    public void add(int number) {
        move(number, 1);
    }

    public void deleteOne(int number) {
        if (count.getOrDefault(number, 0) > 0) {
            move(number, -1);
        }
    }

    public boolean hasFrequency(int frequency) {
        return withFreq.getOrDefault(frequency, 0) > 0;
    }

    private void move(int number, int change) {
        int old = count.getOrDefault(number, 0);
        withFreq.merge(old, -1, Integer::sum); // it leaves its old frequency...
        withFreq.merge(old + change, 1, Integer::sum); // ...and joins the new one
        count.put(number, old + change);
    }
}
