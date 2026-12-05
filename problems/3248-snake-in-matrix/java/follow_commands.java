class Solution {
    public int finalPositionOfSnake(int n, List<String> commands) {
        int r = 0;
        int c = 0;
        for (String cmd : commands) {
            switch (cmd) {
                case "UP" -> r--;
                case "DOWN" -> r++;
                case "LEFT" -> c--;
                default -> c++; // RIGHT
            }
        }
        return r * n + c; // cells are numbered row by row
    }
}
