class Solution {
    public boolean primeSubOperation(int[] nums) {
        boolean[] composite = new boolean[1001];
        composite[0] = composite[1] = true;
        for (int i = 2; i * i <= 1000; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= 1000; j += i) {
                    composite[j] = true;
                }
            }
        }
        int prev = 0;
        for (int x : nums) {
            for (int p = x - prev - 1; p >= 2; p--) { // the biggest prime that keeps x above prev
                if (!composite[p]) {
                    x -= p;
                    break;
                }
            }
            if (x <= prev) {
                return false; // even without subtracting it is not bigger than the one before
            }
            prev = x; // as small as possible leaves the most room for the rest
        }
        return true;
    }
}
