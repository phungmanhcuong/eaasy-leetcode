class Solution {
    public int longestCommonPrefix(int[] arr1, int[] arr2) {
        Set<Integer> prefixes = new HashSet<>();
        for (int x : arr1) {
            for (int v = x; v > 0; v /= 10) {
                prefixes.add(v); // x, x without its last digit, ...
            }
        }
        int best = 0;
        for (int y : arr2) {
            for (int v = y; v > 0; v /= 10) {
                if (prefixes.contains(v)) {
                    best = Math.max(best, String.valueOf(v).length()); // the longest shared prefix of y
                    break;
                }
            }
        }
        return best;
    }
}
