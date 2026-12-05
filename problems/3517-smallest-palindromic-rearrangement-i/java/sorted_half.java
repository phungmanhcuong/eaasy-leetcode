class Solution {
    public String smallestPalindrome(String s) {
        int n = s.length();
        char[] half = s.substring(0, n / 2).toCharArray();
        Arrays.sort(half); // the smallest first half
        StringBuilder sb = new StringBuilder(new String(half));
        if (n % 2 == 1) {
            sb.append(s.charAt(n / 2)); // the middle letter stays
        }
        sb.append(new StringBuilder(new String(half)).reverse()); // the mirror
        return sb.toString();
    }
}
