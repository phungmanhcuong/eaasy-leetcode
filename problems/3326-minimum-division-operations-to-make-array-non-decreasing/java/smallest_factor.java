class Solution {
    public int minOperations(int[] nums) {
        int max = 0;
        for (int x : nums) {
            max = Math.max(max, x);
        }
        int[] spf = new int[max + 1]; // smallest prime factor
        for (int i = 2; i <= max; i++) {
            if (spf[i] == 0) {
                for (int j = i; j <= max; j += i) {
                    if (spf[j] == 0) {
                        spf[j] = i;
                    }
                }
            }
        }
        int ops = 0;
        int[] a = nums.clone();
        for (int i = a.length - 2; i >= 0; i--) { // the last number never needs to shrink
            if (a[i] > a[i + 1]) {
                a[i] = spf[a[i]]; // one operation: x / (greatest proper divisor)
                ops++;
                if (a[i] > a[i + 1]) {
                    return -1; // cannot get any smaller
                }
            }
        }
        return ops;
    }
}
