class Solution {
    public int[] getStrongest(int[] arr, int k) {
        int[] a = arr.clone();
        Arrays.sort(a);
        int median = a[(a.length - 1) / 2];
        int lo = 0;
        int hi = a.length - 1;
        int[] res = new int[k];
        for (int i = 0; i < k; i++) {
            // the strongest value left is at one of the two ends; on a tie the larger value wins
            if (median - a[lo] > a[hi] - median) {
                res[i] = a[lo++];
            } else {
                res[i] = a[hi--];
            }
        }
        return res;
    }
}
