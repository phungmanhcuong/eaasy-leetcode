class Solution {
    public long minCost(int[] arr, int[] brr, long k) {
        long direct = 0;
        for (int i = 0; i < arr.length; i++) {
            direct += Math.abs((long) arr[i] - brr[i]);
        }
        int[] a = arr.clone();
        int[] b = brr.clone();
        Arrays.sort(a);
        Arrays.sort(b);
        long sorted = k; // pay once to reorder, then match smallest with smallest
        for (int i = 0; i < a.length; i++) {
            sorted += Math.abs((long) a[i] - b[i]);
        }
        return Math.min(direct, sorted);
    }
}
