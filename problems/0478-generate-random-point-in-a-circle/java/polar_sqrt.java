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
        double angle = 2 * Math.PI * random.nextDouble();
        double dist = radius * Math.sqrt(random.nextDouble()); // the square root spreads the points evenly by area
        return new double[] {cx + dist * Math.cos(angle), cy + dist * Math.sin(angle)};
    }
}
