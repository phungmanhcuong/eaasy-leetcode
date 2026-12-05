class Solution {
    private final Random random = new Random();

    public int minMoves2(int[] nums) {
        int[] a = nums.clone();
        int median = select(a, a.length / 2);
        long moves = 0;
        for (int x : a) {
            moves += Math.abs((long) x - median);
        }
        return (int) moves;
    }

    /** The k-th smallest element (0-based), by quickselect with a three-way partition. */
    private int select(int[] a, int k) {
        int lo = 0;
        int hi = a.length - 1;
        while (true) {
            int pivot = a[lo + random.nextInt(hi - lo + 1)];
            int lt = lo; // a[lo..lt-1] < pivot
            int gt = hi; // a[gt+1..hi] > pivot
            int i = lo;
            while (i <= gt) {
                if (a[i] < pivot) {
                    swap(a, i++, lt++);
                } else if (a[i] > pivot) {
                    swap(a, i, gt--);
                } else {
                    i++;
                }
            }
            if (k < lt) {
                hi = lt - 1;
            } else if (k > gt) {
                lo = gt + 1;
            } else {
                return pivot; // k falls in the block of elements equal to the pivot
            }
        }
    }

    private void swap(int[] a, int i, int j) {
        int t = a[i];
        a[i] = a[j];
        a[j] = t;
    }
}
