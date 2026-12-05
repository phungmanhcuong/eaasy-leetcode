class Solution {
    public boolean checkOnesSegment(String s) {
        return !s.contains("01"); // a 1 after a 0 would start a second block of ones
    }
}
