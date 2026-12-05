class Solution {
    public int finalValueAfterOperations(String[] operations) {
        int x = 0;
        for (String op : operations) {
            x += op.charAt(1) == '+' ? 1 : -1; // the middle character is always the sign
        }
        return x;
    }
}
