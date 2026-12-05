class Solution {
    public int findPermutationDifference(String s, String t) {
        int[] where = new int[26];
        for (int i = 0; i < s.length(); i++) {
            where[s.charAt(i) - 'a'] = i;
        }
        int total = 0;
        for (int i = 0; i < t.length(); i++) {
            total += Math.abs(i - where[t.charAt(i) - 'a']); // how far this letter moved
        }
        return total;
    }
}
