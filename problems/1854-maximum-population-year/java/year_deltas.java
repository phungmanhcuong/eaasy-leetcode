class Solution {
    public int maximumPopulation(int[][] logs) {
        int[] delta = new int[101]; // years 1950..2050
        for (int[] l : logs) {
            delta[l[0] - 1950]++;
            delta[l[1] - 1950]--; // not alive in the death year
        }
        int alive = 0;
        int best = 0;
        int year = 1950;
        for (int i = 0; i < 101; i++) {
            alive += delta[i];
            if (alive > best) { // strictly more: keeps the earliest year
                best = alive;
                year = 1950 + i;
            }
        }
        return year;
    }
}
