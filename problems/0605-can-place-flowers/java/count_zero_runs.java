class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int room = 0;
        int zeros = 1; // a virtual empty plot before the bed: a run touching the border has one free side
        for (int x : flowerbed) {
            if (x == 0) {
                zeros++;
            } else {
                room += (zeros - 1) / 2; // a run of L empty plots between two flowers holds (L - 1) / 2
                zeros = 0;
            }
        }
        room += zeros / 2; // the last run is closed by a virtual empty plot after the bed: (L + 1 - 1) / 2
        return room >= n;
    }
}
