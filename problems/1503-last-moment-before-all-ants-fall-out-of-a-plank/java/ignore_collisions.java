class Solution {
    public int getLastMoment(int n, int[] left, int[] right) {
        int last = 0;
        for (int x : left) {
            last = Math.max(last, x); // a left-moving ant at x needs x seconds
        }
        for (int x : right) {
            last = Math.max(last, n - x); // a right-moving ant at x needs n - x seconds
        }
        return last;
    }
}
