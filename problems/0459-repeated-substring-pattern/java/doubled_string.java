class Solution {
    public boolean repeatedSubstringPattern(String s) {
        String doubled = s + s;
        // drop the first and last character so that the two trivial occurrences (at 0 and at n) are destroyed
        return doubled.substring(1, doubled.length() - 1).contains(s);
    }
}
