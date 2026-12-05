class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        int[] a = asteroids.clone();
        int size = 0; // a[0..size) is the stack of survivors
        for (int x : a) {
            boolean alive = true;
            while (alive && x < 0 && size > 0 && a[size - 1] > 0) {
                if (a[size - 1] < -x) {
                    size--;
                } else {
                    if (a[size - 1] == -x) {
                        size--;
                    }
                    alive = false;
                }
            }
            if (alive) {
                a[size++] = x; // the write position never passes the read position
            }
        }
        return Arrays.copyOf(a, size);
    }
}
