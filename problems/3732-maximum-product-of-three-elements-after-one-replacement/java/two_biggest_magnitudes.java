class Solution {
    public long maxProduct(int[] nums) {
        long first = 0; // the two largest absolute values
        long second = 0;
        for (int x : nums) {
            long a = Math.abs((long) x);
            if (a > first) {
                second = first;
                first = a;
            } else if (a > second) {
                second = a;
            }
        }
        return first * second * 100_000L; // the replaced number is +100000 or -100000
    }
}
