class Solution {
    public boolean isBalanced(String num) {
        int diff = 0; // even-position sum minus odd-position sum
        for (int i = 0; i < num.length(); i++) {
            int d = num.charAt(i) - '0';
            diff += i % 2 == 0 ? d : -d;
        }
        return diff == 0;
    }
}
