class Solution {
    public int[] closestDivisors(int num) {
        int[] a = closest(num + 1);
        int[] b = closest(num + 2);
        return a[1] - a[0] <= b[1] - b[0] ? a : b;
    }

    /** The two factors of x that are closest to each other. */
    private int[] closest(int x) {
        for (int d = (int) Math.sqrt(x); d >= 1; d--) {
            if (x % d == 0) {
                return new int[] {d, x / d}; // the first divisor below the square root is the closest pair
            }
        }
        return new int[] {1, x};
    }
}
