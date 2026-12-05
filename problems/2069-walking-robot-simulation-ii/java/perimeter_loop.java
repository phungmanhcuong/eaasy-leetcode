class Robot {
    private final List<int[]> cells = new ArrayList<>(); // edge cells in walking order
    private final List<String> dirs = new ArrayList<>(); // the direction used to arrive at each cell
    private int at = 0;
    private boolean moved = false;

    public Robot(int width, int height) {
        cells.add(new int[] {0, 0});
        dirs.add("South"); // after a full loop the robot arrives at (0, 0) walking south
        for (int x = 1; x < width; x++) {
            cells.add(new int[] {x, 0});
            dirs.add("East");
        }
        for (int y = 1; y < height; y++) {
            cells.add(new int[] {width - 1, y});
            dirs.add("North");
        }
        for (int x = width - 2; x >= 0; x--) {
            cells.add(new int[] {x, height - 1});
            dirs.add("West");
        }
        for (int y = height - 2; y >= 1; y--) {
            cells.add(new int[] {0, y});
            dirs.add("South");
        }
    }

    public void step(int num) {
        moved = true;
        at = (int) ((at + (long) num) % cells.size());
    }

    public int[] getPos() {
        return cells.get(at).clone();
    }

    public String getDir() {
        return moved ? dirs.get(at) : "East"; // before any move it faces east
    }
}
