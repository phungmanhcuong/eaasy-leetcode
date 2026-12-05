class Solution {
    public int findSmallestInteger(int[] nums, int value) {
        int[] count = new int[value]; // numbers with each remainder mod value
        for (int x : nums) {
            count[((x % value) + value) % value]++; // keep remainders non-negative
        }
        int m = 0;
        while (count[m % value] > 0) {
            count[m % value]--; // one number becomes m
            m++;
        }
        return m;
    }
}
