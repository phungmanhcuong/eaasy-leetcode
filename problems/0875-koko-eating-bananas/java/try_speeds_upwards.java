class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        for (int speed = 1; ; speed++) {
            long total = 0;
            for (int p : piles) {
                total += (p + speed - 1) / speed;
            }
            if (total <= h) {
                return speed;
            }
        }
    }
}
