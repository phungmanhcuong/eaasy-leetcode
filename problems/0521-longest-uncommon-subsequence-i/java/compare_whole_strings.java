class Solution {
    public int findLUSlength(String a, String b) {
        if (a.equals(b)) {
            return -1; // every subsequence of one is a subsequence of the other
        }
        return Math.max(a.length(), b.length()); // the longer string cannot be a subsequence of the other
    }
}
