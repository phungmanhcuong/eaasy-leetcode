class RLEIterator {
    private final int[] encoding;
    private int index = 0; // the current run is encoding[index] copies of encoding[index + 1]

    public RLEIterator(int[] encoding) {
        this.encoding = encoding.clone();
    }

    public int next(int n) {
        while (index < encoding.length && encoding[index] < n) {
            n -= encoding[index]; // use up the whole run and move on
            index += 2;
        }
        if (index >= encoding.length) {
            return -1; // exhausted
        }
        encoding[index] -= n; // the last element consumed lies inside this run
        return encoding[index + 1];
    }
}
