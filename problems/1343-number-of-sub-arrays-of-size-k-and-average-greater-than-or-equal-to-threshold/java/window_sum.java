class Solution {
    public int numOfSubarrays(int[] arr, int k, int threshold) {
        int need = k * threshold; // compare sums instead of averages: no division
        int sum = 0;
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i];
            if (i >= k) {
                sum -= arr[i - k]; // the element that left the window
            }
            if (i >= k - 1 && sum >= need) {
                count++;
            }
        }
        return count;
    }
}
