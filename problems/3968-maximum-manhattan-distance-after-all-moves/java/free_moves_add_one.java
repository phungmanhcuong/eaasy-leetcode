class Solution {
    public int maxDistance(String moves) {
        int x = 0;
        int y = 0;
        int free = 0;
        for (char c : moves.toCharArray()) {
            switch (c) {
                case 'U' -> y++;
                case 'D' -> y--;
                case 'L' -> x--;
                case 'R' -> x++;
                default -> free++;
            }
        }
        return Math.abs(x) + Math.abs(y) + free; // each '_' steps one more unit away
    }
}
