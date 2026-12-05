class Solution {
    public int minMoves2(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        long moves = 0;
        // the smallest and the largest must meet somewhere between them: together they need (largest - smallest)
        for (int lo = 0, hi = a.length - 1; lo < hi; lo++, hi--) {
            moves += (long) a[hi] - a[lo];
        }
        return (int) moves;
    }
}
