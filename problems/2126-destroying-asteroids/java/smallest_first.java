class Solution {
    public boolean asteroidsDestroyed(int mass, int[] asteroids) {
        int[] a = asteroids.clone();
        Arrays.sort(a);
        long m = mass; // the mass can pass 32 bits
        for (int x : a) {
            if (m < x) {
                return false; // the smallest one left is already too big
            }
            m += x;
        }
        return true;
    }
}
