class Solution {
    public int sumOddLengthSubarrays(int[] arr) {
        int n = arr.length;
        int total = 0;
        for (int i = 0; i < n; i++) {
            int subarrays = (i + 1) * (n - i); // choices of start (0..i) times choices of end (i..n-1)
            total += arr[i] * ((subarrays + 1) / 2); // the odd-length ones: half, rounded up
        }
        return total;
    }
}
