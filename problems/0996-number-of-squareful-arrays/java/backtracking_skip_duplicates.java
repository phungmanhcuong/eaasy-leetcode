class Solution {
    private int[] a;
    private boolean[] used;
    private int count;

    public int numSquarefulPerms(int[] nums) {
        a = nums.clone();
        Arrays.sort(a); // equal values become neighbours
        used = new boolean[a.length];
        count = 0;
        place(0, -1);
        return count;
    }

    private void place(int position, int previous) {
        if (position == a.length) {
            count++;
            return;
        }
        for (int i = 0; i < a.length; i++) {
            if (used[i]) {
                continue;
            }
            if (i > 0 && a[i] == a[i - 1] && !used[i - 1]) {
                continue; // the same value was already tried at this position
            }
            if (previous >= 0 && !isSquare((long) a[previous] + a[i])) {
                continue;
            }
            used[i] = true;
            place(position + 1, i);
            used[i] = false;
        }
    }

    private boolean isSquare(long x) {
        long r = (long) Math.sqrt((double) x);
        while (r * r > x) {
            r--;
        }
        while ((r + 1) * (r + 1) <= x) {
            r++;
        }
        return r * r == x;
    }
}
