class Solution {
    public int countLatticePoints(int[][] circles) {
        int count = 0;
        for (int x = 0; x <= 200; x++) { // every circle fits inside 0..200
            for (int y = 0; y <= 200; y++) {
                for (int[] c : circles) {
                    int dx = x - c[0];
                    int dy = y - c[1];
                    if (dx * dx + dy * dy <= c[2] * c[2]) {
                        count++; // inside at least one circle; count it once
                        break;
                    }
                }
            }
        }
        return count;
    }
}
