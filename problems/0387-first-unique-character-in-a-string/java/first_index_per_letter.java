class Solution {
    public int firstUniqChar(String s) {
        int[] first = new int[26]; // -1: not seen; -2: seen more than once; otherwise the index of its only occurrence
        Arrays.fill(first, -1);
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            first[c] = first[c] == -1 ? i : -2;
        }
        int best = Integer.MAX_VALUE;
        for (int idx : first) {
            if (idx >= 0) {
                best = Math.min(best, idx);
            }
        }
        return best == Integer.MAX_VALUE ? -1 : best;
    }
}
