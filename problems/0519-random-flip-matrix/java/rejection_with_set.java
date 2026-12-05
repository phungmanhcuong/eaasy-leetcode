class Solution {
    private final int rows;
    private final int cols;
    private final Set<Integer> flipped = new HashSet<>();
    private final Random random = new Random();

    public Solution(int m, int n) {
        rows = m;
        cols = n;
    }

    public int[] flip() {
        while (true) {
            int cell = random.nextInt(rows * cols);
            if (flipped.add(cell)) { // not flipped before: accept
                return new int[] {cell / cols, cell % cols};
            }
        }
    }

    public void reset() {
        flipped.clear();
    }
}
