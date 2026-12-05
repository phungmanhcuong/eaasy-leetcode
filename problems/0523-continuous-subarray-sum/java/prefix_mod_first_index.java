class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        Map<Integer, Integer> firstIndex = new HashMap<>(); // prefix remainder -> earliest prefix length with it
        firstIndex.put(0, 0); // the empty prefix
        int rem = 0;
        for (int i = 0; i < nums.length; i++) {
            rem = (rem + nums[i]) % k; // remainder of the prefix of length i + 1
            Integer first = firstIndex.putIfAbsent(rem, i + 1);
            // the same remainder at prefix lengths `first` and i + 1: the elements between sum to a multiple of k
            if (first != null && i + 1 - first >= 2) {
                return true;
            }
        }
        return false;
    }
}
