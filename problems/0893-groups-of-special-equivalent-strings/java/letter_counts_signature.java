class Solution {
    public int numSpecialEquivGroups(String[] words) {
        Set<String> groups = new HashSet<>();
        for (String w : words) {
            int[] count = new int[52]; // 26 counters for even positions, then 26 for odd positions
            for (int i = 0; i < w.length(); i++) {
                count[w.charAt(i) - 'a' + 26 * (i % 2)]++;
            }
            groups.add(Arrays.toString(count));
        }
        return groups.size();
    }
}
