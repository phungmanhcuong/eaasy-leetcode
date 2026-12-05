class Solution {
    public boolean isPossible(int[] nums) {
        Map<Integer, Integer> left = new HashMap<>(); // copies of each value not yet placed
        Map<Integer, Integer> ending = new HashMap<>(); // valid subsequences (length >= 3) ending at each value
        for (int x : nums) {
            left.merge(x, 1, Integer::sum);
        }
        for (int x : nums) {
            if (left.get(x) == 0) {
                continue; // already used as the 2nd or 3rd element of a new subsequence
            }
            left.merge(x, -1, Integer::sum);
            if (ending.getOrDefault(x - 1, 0) > 0) {
                ending.merge(x - 1, -1, Integer::sum); // extend an existing subsequence
                ending.merge(x, 1, Integer::sum);
            } else if (left.getOrDefault(x + 1, 0) > 0 && left.getOrDefault(x + 2, 0) > 0) {
                left.merge(x + 1, -1, Integer::sum); // start a new one: reserve x + 1 and x + 2 now
                left.merge(x + 2, -1, Integer::sum);
                ending.merge(x + 2, 1, Integer::sum);
            } else {
                return false; // x can neither extend nor start a subsequence
            }
        }
        return true;
    }
}
