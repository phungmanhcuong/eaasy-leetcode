class Solution {
    public int sumIndicesWithKSetBits(List<Integer> nums, int k) {
        int total = 0;
        for (int i = 0; i < nums.size(); i++) {
            if (Integer.bitCount(i) == k) { // the index, not the value
                total += nums.get(i);
            }
        }
        return total;
    }
}
