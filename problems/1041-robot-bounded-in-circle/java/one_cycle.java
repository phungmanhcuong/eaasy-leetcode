class Solution {
    public boolean isRobotBounded(String instructions) {
        int[][] dirs = {{0, 1}, {1, 0}, {0, -1}, {-1, 0}}; // north, east, south, west
        int x = 0;
        int y = 0;
        int heading = 0;
        for (char c : instructions.toCharArray()) {
            if (c == 'G') {
                x += dirs[heading][0];
                y += dirs[heading][1];
            } else if (c == 'R') {
                heading = (heading + 1) % 4;
            } else {
                heading = (heading + 3) % 4;
            }
        }
        // back at the start, or turned: the displacement rotates and cancels within four cycles
        return (x == 0 && y == 0) || heading != 0;
    }
}
