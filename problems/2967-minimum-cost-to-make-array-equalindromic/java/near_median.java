class Solution {
    public long minimumCost(int[] nums) {
        int[] a = nums.clone();
        Arrays.sort(a);
        int n = a.length;
        long best = Long.MAX_VALUE;
        for (int mid : new int[] {a[(n - 1) / 2], a[n / 2]}) { // both middle values (same for odd n)
            long down = mid;
            while (!isPalindrome(down)) {
                down--; // closest palindrome at or below the median
            }
            long up = mid;
            while (!isPalindrome(up)) {
                up++; // closest palindrome at or above the median
            }
            best = Math.min(best, Math.min(cost(a, down), cost(a, up)));
        }
        return best;
    }

    private boolean isPalindrome(long x) {
        String s = Long.toString(x);
        return new StringBuilder(s).reverse().toString().equals(s);
    }

    private long cost(int[] a, long y) {
        long total = 0;
        for (int x : a) {
            total += Math.abs(x - y);
        }
        return total;
    }
}
