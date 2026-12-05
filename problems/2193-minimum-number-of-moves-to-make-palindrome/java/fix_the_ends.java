class Solution {
    public int minMovesToMakePalindrome(String s) {
        StringBuilder sb = new StringBuilder(s);
        int moves = 0;
        while (sb.length() > 1) {
            int n = sb.length();
            int j = sb.lastIndexOf(String.valueOf(sb.charAt(0))); // the last copy of the first letter
            if (j == 0) { // no partner: this letter goes to the middle
                moves += n / 2;
                sb.deleteCharAt(0);
            } else {
                moves += n - 1 - j; // swap that copy step by step to the end
                sb.deleteCharAt(j);
                sb.deleteCharAt(0); // both ends now match; drop them
            }
        }
        return moves;
    }
}
