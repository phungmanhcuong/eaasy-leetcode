class Solution {
    public int maxPointsInsideSquare(int[][] points, String s) {
        int[] first = new int[26]; // closest distance per tag
        Arrays.fill(first, Integer.MAX_VALUE);
        int limit = Integer.MAX_VALUE; // the square must stay below every tag's second-closest distance
        for (int i = 0; i < points.length; i++) {
            int d = Math.max(Math.abs(points[i][0]), Math.abs(points[i][1])); // smallest square that holds it
            int t = s.charAt(i) - 'a';
            if (d < first[t]) {
                limit = Math.min(limit, first[t]); // the old closest becomes a second-closest
                first[t] = d;
            } else {
                limit = Math.min(limit, d);
            }
        }
        int count = 0;
        for (int f : first) {
            if (f < limit) {
                count++;
            }
        }
        return count;
    }
}
