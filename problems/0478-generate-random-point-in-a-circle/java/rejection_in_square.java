class Solution {
    private final double radius;
    private final double cx;
    private final double cy;
    private final Random random = new Random();

    public Solution(double radius, double x_center, double y_center) {
        this.radius = radius;
        this.cx = x_center;
        this.cy = y_center;
    }

    public double[] randPoint() {
        while (true) {
            double dx = (2 * random.nextDouble() - 1) * radius; // uniform in the bounding square
            double dy = (2 * random.nextDouble() - 1) * radius;
            if (dx * dx + dy * dy <= radius * radius) {
                return new double[] {cx + dx, cy + dy}; // inside the circle: accept
            }
        }
    }
}
