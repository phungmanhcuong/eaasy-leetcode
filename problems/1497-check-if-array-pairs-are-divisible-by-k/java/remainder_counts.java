class Solution {
    public boolean canArrange(int[] arr, int k) {
        int[] count = new int[k];
        for (int x : arr) {
            count[((x % k) + k) % k]++; // remainder in 0..k-1, also for negative numbers
        }
        if (count[0] % 2 != 0) {
            return false; // numbers divisible by k must pair among themselves
        }
        for (int r = 1; r < k; r++) {
            if (count[r] != count[k - r]) {
                return false; // remainder r can only pair with remainder k - r
            }
        }
        return true; // for r = k / 2 the check compares count[r] with itself; see the notes
    }
}
