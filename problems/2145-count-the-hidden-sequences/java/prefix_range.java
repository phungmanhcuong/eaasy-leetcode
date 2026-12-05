class Solution {
    public int numberOfArrays(int[] differences, int lower, int upper) {
        long value = 0; // the sequence when it starts at 0
        long low = 0;
        long high = 0;
        for (int d : differences) {
            value += d;
            low = Math.min(low, value);
            high = Math.max(high, value);
        }
        long starts = (upper - lower) - (high - low) + 1; // how far the whole shape can slide
        return (int) Math.max(0, starts);
    }
}
