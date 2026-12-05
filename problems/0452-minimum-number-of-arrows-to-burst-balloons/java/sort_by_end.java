class Solution {
    public int findMinArrowShots(int[][] points) {
        int[][] sorted = points.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[1], b[1])); // compare, not subtract: no overflow
        int arrows = 0;
        long arrowAt = Long.MIN_VALUE; // position of the last arrow
        for (int[] b : sorted) {
            if (b[0] > arrowAt) { // the last arrow misses this balloon
                arrows++;
                arrowAt = b[1]; // shoot as far right as this balloon allows
            }
        }
        return arrows;
    }
}
