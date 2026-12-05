class Solution {
    public int minOperations(int[] nums, int[] numsDivide) {
        int g = 0;
        for (int x : numsDivide) {
            g = gcd(g, x); // a divisor of all of them = a divisor of their gcd
        }
        int[] a = nums.clone();
        Arrays.sort(a);
        for (int i = 0; i < a.length; i++) {
            if (g % a[i] == 0) {
                return i; // delete everything smaller
            }
        }
        return -1;
    }

    private int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}
