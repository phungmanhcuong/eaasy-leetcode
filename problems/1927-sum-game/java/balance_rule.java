class Solution {
    public boolean sumGame(String num) {
        int half = num.length() / 2;
        int diff = 0; // left digit sum minus right digit sum
        int marks = 0; // '?' on the left minus '?' on the right
        int total = 0;
        for (int i = 0; i < num.length(); i++) {
            char c = num.charAt(i);
            int side = i < half ? 1 : -1;
            if (c == '?') {
                marks += side;
                total++;
            } else {
                diff += side * (c - '0');
            }
        }
        if (total % 2 == 1) {
            return true; // Alice places the last digit and can spoil the balance
        }
        // Bob can always answer Alice's digit d with 9 - d on the other side; he wins only if
        // the left needs exactly 9 per pair of extra right-side '?' to balance
        return 2 * diff != -9 * marks;
    }
}
