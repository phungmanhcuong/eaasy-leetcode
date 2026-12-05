class Solution {
    public int numOfSubarrays(int[] arr) {
        long odd = 0;
        long even = 1; // the empty prefix has sum 0 (even)
        long count = 0;
        int prefix = 0;
        for (int x : arr) {
            prefix = (prefix + x) % 2;
            if (prefix == 1) {
                count += even; // odd minus even = odd
                odd++;
            } else {
                count += odd;
                even++;
            }
        }
        return (int) (count % 1_000_000_007);
    }
}
