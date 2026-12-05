class Solution {
    public int subarraysDivByK(int[] nums, int k) {
        int[] seen = new int[k]; // seen[r]: prefixes so far whose sum has remainder r
        seen[0] = 1; // the empty prefix
        int remainder = 0;
        int count = 0;
        for (int x : nums) {
            remainder = ((remainder + x) % k + k) % k; // Java's % can be negative: normalise to 0..k-1
            count += seen[remainder]; // each earlier prefix with the same remainder gives a divisible subarray
            seen[remainder]++;
        }
        return count;
    }
}
