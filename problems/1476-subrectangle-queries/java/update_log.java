class SubrectangleQueries {
    private final int[][] grid;
    private final List<int[]> updates = new ArrayList<>(); // {row1, col1, row2, col2, value}, oldest first

    public SubrectangleQueries(int[][] rectangle) {
        grid = rectangle;
    }

    public void updateSubrectangle(int row1, int col1, int row2, int col2, int newValue) {
        updates.add(new int[] {row1, col1, row2, col2, newValue}); // just remember it
    }

    public int getValue(int row, int col) {
        for (int i = updates.size() - 1; i >= 0; i--) { // the newest update wins
            int[] u = updates.get(i);
            if (u[0] <= row && row <= u[2] && u[1] <= col && col <= u[3]) {
                return u[4];
            }
        }
        return grid[row][col]; // no update covers this cell
    }
}
