class Solution {
    public int findMaxLength(int[] nums) {
        Map<Integer, Integer> firstIndex = new HashMap<>(); // balance -> earliest prefix length where it occurred
        firstIndex.put(0, 0); // the empty prefix
        int balance = 0; // (number of ones) - (number of zeros) so far
        int best = 0;
        for (int i = 0; i < nums.length; i++) {
            balance += nums[i] == 1 ? 1 : -1;
            Integer first = firstIndex.putIfAbsent(balance, i + 1);
            if (first != null) {
                best = Math.max(best, i + 1 - first); // between the two prefixes ones and zeros cancel
            }
        }
        return best;
    }
}
