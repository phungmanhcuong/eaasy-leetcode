class Solution {
    public boolean canPartition(int[] nums) {
        int sum = 0;
        for (int x : nums) {
            sum += x;
        }
        if (sum % 2 != 0) {
            return false;
        }
        java.math.BigInteger bits = java.math.BigInteger.ONE; // bit t is set when total t is reachable
        for (int x : nums) {
            bits = bits.or(bits.shiftLeft(x)); // every reachable total, with and without x
        }
        return bits.testBit(sum / 2);
    }
}
