class ATM {
    private static final int[] VALUE = {20, 50, 100, 200, 500};
    private final long[] count = new long[5];

    public ATM() {
    }

    public void deposit(int[] banknotesCount) {
        for (int i = 0; i < 5; i++) {
            count[i] += banknotesCount[i];
        }
    }

    public int[] withdraw(int amount) {
        int[] take = new int[5];
        long left = amount;
        for (int i = 4; i >= 0; i--) { // the machine always prefers larger notes
            take[i] = (int) Math.min(count[i], left / VALUE[i]);
            left -= (long) take[i] * VALUE[i];
        }
        if (left != 0) {
            return new int[] {-1}; // cannot pay exactly: take nothing
        }
        for (int i = 0; i < 5; i++) {
            count[i] -= take[i];
        }
        return take;
    }
}
