class Solution {
    public int minOperations(int[] nums) {
        final int limit = 100_100; // the next prime after 10^5 is 100003
        boolean[] composite = new boolean[limit + 1];
        composite[0] = true;
        composite[1] = true; // 0 and 1 are not prime
        for (int i = 2; (long) i * i <= limit; i++) {
            if (!composite[i]) {
                for (int j = i * i; j <= limit; j += i) {
                    composite[j] = true;
                }
            }
        }
        int ops = 0;
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i];
            boolean wantPrime = i % 2 == 0;
            while (composite[x] == wantPrime) { // prime is wanted but x is not, or the other way round
                x++;
            }
            ops += x - nums[i];
        }
        return ops;
    }
}
