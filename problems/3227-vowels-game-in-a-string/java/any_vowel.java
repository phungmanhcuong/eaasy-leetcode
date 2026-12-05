class Solution {
    public boolean doesAliceWin(String s) {
        for (char c : s.toCharArray()) {
            if ("aeiou".indexOf(c) >= 0) {
                return true; // Alice has a winning first move
            }
        }
        return false; // Alice cannot move at all
    }
}
