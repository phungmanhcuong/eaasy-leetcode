class Solution {
    public boolean rotateString(String s, String goal) {
        // every rotation of s is a window of length n in s + s, and nothing else of that length is
        return s.length() == goal.length() && (s + s).contains(goal);
    }
}
