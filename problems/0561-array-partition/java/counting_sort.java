class Solution {
    public int arrayPairSum(int[] nums) {
        int offset = 10000; // values lie in [-10^4, 10^4]
        int[] count = new int[2 * offset + 1];
        for (int x : nums) {
            count[x + offset]++;
        }
        int sum = 0;
        boolean take = true; // is the next element (in sorted order) the smaller one of its pair?
        for (int v = 0; v < count.length; v++) {
            for (int c = count[v]; c > 0; c--) {
                if (take) {
                    sum += v - offset;
                }
                take = !take;
            }
        }
        return sum;
    }
}
