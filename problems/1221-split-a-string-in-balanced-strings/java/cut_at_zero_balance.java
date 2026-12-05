class Solution {
    public int balancedStringSplit(String s) {
        int balance = 0;
        int pieces = 0;
        for (char c : s.toCharArray()) {
            balance += c == 'R' ? 1 : -1;
            if (balance == 0) {
                pieces++; // the earliest possible end of a balanced piece
            }
        }
        return pieces;
    }
}
