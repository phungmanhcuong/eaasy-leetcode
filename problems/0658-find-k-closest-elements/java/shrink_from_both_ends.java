class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int lo = 0;
        int hi = arr.length - 1;
        while (hi - lo + 1 > k) {
            if (x - arr[lo] > arr[hi] - x) {
                lo++; // the left end is strictly farther
            } else {
                hi--; // the right end is farther, or a tie (the larger value goes)
            }
        }
        List<Integer> res = new ArrayList<>(k);
        for (int i = lo; i <= hi; i++) {
            res.add(arr[i]);
        }
        return res;
    }
}
