class Solution {
    public boolean canPlaceFlowers(int[] flowerbed, int n) {
        int[] bed = flowerbed.clone();
        int planted = 0;
        for (int i = 0; i < bed.length && planted < n; i++) {
            boolean leftFree = i == 0 || bed[i - 1] == 0; // the border counts as a free neighbour
            boolean rightFree = i == bed.length - 1 || bed[i + 1] == 0;
            if (bed[i] == 0 && leftFree && rightFree) {
                bed[i] = 1; // planting as early as possible never costs a later place
                planted++;
            }
        }
        return planted >= n;
    }
}
