class Solution {
    public boolean checkValidString(String s) {
        int lo = 0; // fewest open brackets possible so far (stars used as ')' or empty where that helps)
        int hi = 0; // most open brackets possible so far (stars used as '(')
        for (char c : s.toCharArray()) {
            if (c == '(') {
                lo++;
                hi++;
            } else if (c == ')') {
                lo--;
                hi--;
            } else {
                lo--; // star as ')'
                hi++; // star as '('
            }
            if (hi < 0) {
                return false; // even with every star as '(' there is a ')' without a partner
            }
            lo = Math.max(lo, 0); // a negative count is not a valid choice: treat that star as empty instead
        }
        return lo == 0; // zero open brackets must be among the possibilities
    }
}
