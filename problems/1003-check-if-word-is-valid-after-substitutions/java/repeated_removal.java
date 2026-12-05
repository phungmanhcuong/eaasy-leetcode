class Solution {
    public boolean isValid(String s) {
        String cur = s;
        while (cur.contains("abc")) {
            cur = cur.replace("abc", ""); // undo every insertion that is currently visible
        }
        return cur.isEmpty();
    }
}
