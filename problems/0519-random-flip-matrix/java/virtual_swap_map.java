class Solution {
    private final int rows;
    private final int cols;
    private int remaining; // cells 0..remaining-1 of the virtual array are the ones not flipped yet
    private final Map<Integer, Integer> moved = new HashMap<>(); // positions whose content differs from their index
    private final Random random = new Random();

    public Solution(int m, int n) {
        rows = m;
        cols = n;
        remaining = m * n;
    }

    public int[] flip() {
        int i = random.nextInt(remaining); // a random position among the unflipped ones
        remaining--;
        int cell = moved.getOrDefault(i, i); // the cell id stored there
        // move the last unflipped cell into position i, as a Fisher-Yates swap would
        moved.put(i, moved.getOrDefault(remaining, remaining));
        return new int[] {cell / cols, cell % cols};
    }

    public void reset() {
        moved.clear();
        remaining = rows * cols;
    }
}
