class Solution {
    public List<Integer> findClosestElements(int[] arr, int k, int x) {
        int lo = 0;
        int hi = arr.length - k; // candidate left ends of the window
        while (lo < hi) {
            int mid = (lo + hi) >>> 1;
            // compare the element that would leave (arr[mid]) with the one that would enter (arr[mid + k])
            if (x - arr[mid] > arr[mid + k] - x) {
                lo = mid + 1; // the entering element is strictly closer: the window must move right
            } else {
                hi = mid; // a tie keeps the smaller element
            }
        }
        List<Integer> res = new ArrayList<>(k);
        for (int i = lo; i < lo + k; i++) {
            res.add(arr[i]);
        }
        return res;
    }
}
