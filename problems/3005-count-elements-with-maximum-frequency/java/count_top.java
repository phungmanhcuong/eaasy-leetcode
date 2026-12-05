class Solution {
    public int maxFrequencyElements(int[] nums) {
        Map<Integer, Integer> count = new HashMap<>();
        int top = 0;
        for (int x : nums) {
            top = Math.max(top, count.merge(x, 1, Integer::sum));
        }
        int total = 0;
        for (int c : count.values()) {
            if (c == top) {
                total += c; // every copy of a most-frequent value
            }
        }
        return total;
    }
}
