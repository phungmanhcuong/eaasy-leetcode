class Solution {
    public int visiblePoints(List<List<Integer>> points, int angle, List<Integer> location) {
        int x0 = location.get(0);
        int y0 = location.get(1);
        int onSpot = 0;
        List<Double> angles = new ArrayList<>();
        for (List<Integer> p : points) {
            int dx = p.get(0) - x0;
            int dy = p.get(1) - y0;
            if (dx == 0 && dy == 0) {
                onSpot++; // always visible, whatever the direction
            } else {
                angles.add(Math.toDegrees(Math.atan2(dy, dx)));
            }
        }
        Collections.sort(angles);
        int m = angles.size();
        for (int i = 0; i < m; i++) {
            angles.add(angles.get(i) + 360); // a second lap, so a view can cross the 180/-180 line
        }
        int best = 0;
        int left = 0;
        for (int right = 0; right < angles.size(); right++) {
            while (angles.get(right) - angles.get(left) > angle + 1e-9) {
                left++; // too wide: drop points from the left
            }
            best = Math.max(best, right - left + 1);
        }
        return Math.min(best, m) + onSpot;
    }
}
