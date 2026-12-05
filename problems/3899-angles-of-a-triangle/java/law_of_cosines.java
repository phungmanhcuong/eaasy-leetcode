class Solution {
    public double[] internalAngles(int[] sides) {
        double a = sides[0];
        double b = sides[1];
        double c = sides[2];
        if (a + b <= c || a + c <= b || b + c <= a) {
            return new double[0]; // flat or impossible
        }
        double[] ang = {
            angle(b, c, a), // opposite a
            angle(a, c, b), // opposite b
            angle(a, b, c) // opposite c
        };
        Arrays.sort(ang);
        return ang;
    }

    private double angle(double x, double y, double opposite) {
        return Math.toDegrees(Math.acos((x * x + y * y - opposite * opposite) / (2 * x * y)));
    }
}
