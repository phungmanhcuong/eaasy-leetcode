class Solution {
    public int minimumSum(int n, int k) {
        int low = Math.min(n, k / 2); // 1..k/2: the smaller number of each forbidden pair
        int high = n - low; // the rest: k, k+1, ...
        return low * (low + 1) / 2 + high * k + high * (high - 1) / 2;
    }
}
