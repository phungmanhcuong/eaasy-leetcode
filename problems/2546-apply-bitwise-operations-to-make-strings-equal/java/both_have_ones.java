class Solution {
    public boolean makeStringsEqual(String s, String target) {
        return s.contains("1") == target.contains("1"); // a 1 can never appear or disappear completely
    }
}
