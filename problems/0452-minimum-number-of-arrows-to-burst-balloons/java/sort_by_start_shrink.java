class Solution {
    public int findMinArrowShots(int[][] points) {
        int[][] sorted = points.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a[0], b[0]));
        int arrows = 1;
        int commonEnd = sorted[0][1]; // right end of the part shared by all balloons of the current group
        for (int i = 1; i < sorted.length; i++) {
            if (sorted[i][0] <= commonEnd) {
                commonEnd = Math.min(commonEnd, sorted[i][1]); // joins the group; the shared part may shrink
            } else {
                arrows++; // nothing in common any more: a new group
                commonEnd = sorted[i][1];
            }
        }
        return arrows;
    }
}
