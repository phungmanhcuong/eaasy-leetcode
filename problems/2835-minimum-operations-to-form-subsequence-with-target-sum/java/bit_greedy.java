class Solution {
    public int minOperations(List<Integer> nums, int target) {
        long sum = 0;
        long[] count = new long[64]; // count[b]: pieces of size 2^b
        for (int x : nums) {
            sum += x;
            count[Integer.numberOfTrailingZeros(x)]++;
        }
        if (sum < target) {
            return -1; // not enough in total
        }
        int ops = 0;
        for (int b = 0; b < 31; b++) {
            if ((target >> b & 1) == 1) { // target needs a piece of size 2^b
                if (count[b] > 0) {
                    count[b]--;
                } else {
                    int j = b + 1;
                    while (count[j] == 0) {
                        j++; // the nearest bigger piece
                    }
                    ops += j - b; // halve it j - b times
                    count[j]--;
                    for (int t = b; t < j; t++) {
                        count[t]++; // halving leaves one piece of each size 2^b..2^(j-1) after using one 2^b
                    }
                }
            }
            count[b + 1] += count[b] / 2; // unused small pieces add up to bigger ones
        }
        return ops;
    }
}
