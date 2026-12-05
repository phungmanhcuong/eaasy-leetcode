class Solution {
    public boolean uniqueOccurrences(int[] arr) {
        Map<Integer, Integer> count = new HashMap<>();
        for (int x : arr) {
            count.merge(x, 1, Integer::sum);
        }
        Set<Integer> seen = new HashSet<>();
        for (int c : count.values()) {
            if (!seen.add(c)) {
                return false; // two values occur equally often
            }
        }
        return true;
    }
}
