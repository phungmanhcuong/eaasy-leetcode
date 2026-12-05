class DataStream {
    private final int value;
    private final int k;
    private int run = 0; // how many of the latest numbers in a row equal value

    public DataStream(int value, int k) {
        this.value = value;
        this.k = k;
    }

    public boolean consec(int num) {
        run = num == value ? run + 1 : 0;
        return run >= k;
    }
}
