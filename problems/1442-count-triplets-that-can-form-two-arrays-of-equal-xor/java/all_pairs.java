class Solution {
    public int countTriplets(int[] arr) {
        int total = 0;
        for (int i = 0; i < arr.length; i++) {
            int x = 0;
            for (int k = i; k < arr.length; k++) {
                x ^= arr[k];
                if (x == 0) {
                    total += k - i; // j can be any of i + 1 .. k
                }
            }
        }
        return total;
    }
}
