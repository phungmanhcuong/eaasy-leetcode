class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        int[] ho = houses.clone();
        int[] he = heaters.clone();
        Arrays.sort(ho);
        Arrays.sort(he);
        int radius = 0;
        int j = 0; // the heater nearest to the current house; it never moves left as the houses move right
        for (int house : ho) {
            while (j + 1 < he.length && Math.abs(he[j + 1] - house) <= Math.abs(he[j] - house)) {
                j++;
            }
            radius = Math.max(radius, Math.abs(he[j] - house));
        }
        return radius;
    }
}
