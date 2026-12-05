class Solution {
    public boolean canBeValid(String s, String locked) {
        int n = s.length();
        if (n % 2 == 1) {
            return false; // brackets come in pairs
        }
        int canOpen = 0; // left to right: brackets that could be '(' minus locked ')'
        for (int i = 0; i < n; i++) {
            canOpen += locked.charAt(i) == '0' || s.charAt(i) == '(' ? 1 : -1;
            if (canOpen < 0) {
                return false; // a locked ')' has nothing to close
            }
        }
        int canClose = 0; // right to left: brackets that could be ')' minus locked '('
        for (int i = n - 1; i >= 0; i--) {
            canClose += locked.charAt(i) == '0' || s.charAt(i) == ')' ? 1 : -1;
            if (canClose < 0) {
                return false; // a locked '(' is never closed
            }
        }
        return true;
    }
}
