class CustomStack {
    private final int[] values;
    private final int[] pending; // pending[i]: extra amount for elements 0 .. i, not yet applied
    private int size = 0;

    public CustomStack(int maxSize) {
        values = new int[maxSize];
        pending = new int[maxSize];
    }

    public void push(int x) {
        if (size < values.length) {
            values[size] = x;
            pending[size] = 0;
            size++;
        }
    }

    public int pop() {
        if (size == 0) {
            return -1;
        }
        int i = --size;
        int result = values[i] + pending[i];
        if (i > 0) {
            pending[i - 1] += pending[i]; // the increment also covered everything below
        }
        pending[i] = 0;
        return result;
    }

    public void increment(int k, int val) {
        int top = Math.min(k, size) - 1; // the highest position the increment reaches
        if (top >= 0) {
            pending[top] += val;
        }
    }
}
