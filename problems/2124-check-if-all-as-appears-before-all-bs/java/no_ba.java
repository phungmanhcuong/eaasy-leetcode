class Solution {
    public boolean checkString(String s) {
        return !s.contains("ba"); // a b followed by an a is the only way to break the order
    }
}
