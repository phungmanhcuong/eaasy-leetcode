class Solution {
    public int lastRemaining(int n) {
        if (n == 1) {
            return 1;
        }
        // after the first sweep the even numbers 2, 4, ... remain: n/2 of them, now swept from the right.
        // Sweeping k numbers from the right is the mirror image of sweeping them from the left.
        return 2 * (n / 2 + 1 - lastRemaining(n / 2));
    }
}
