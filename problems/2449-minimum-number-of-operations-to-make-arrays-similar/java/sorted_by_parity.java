class Solution {
    public long makeSimilar(int[] nums, int[] target) {
        return (gaps(nums, target, 1) + gaps(nums, target, 0)) / 4; // one step closes 2 up and 2 down
    }

    /** Sum of |a - b| over the sorted numbers of one parity. */
    private long gaps(int[] nums, int[] target, int parity) {
        int[] a = Arrays.stream(nums).filter(x -> x % 2 == parity).sorted().toArray();
        int[] b = Arrays.stream(target).filter(x -> x % 2 == parity).sorted().toArray();
        long total = 0;
        for (int i = 0; i < a.length; i++) {
            total += Math.abs(a[i] - b[i]);
        }
        return total;
    }
}
