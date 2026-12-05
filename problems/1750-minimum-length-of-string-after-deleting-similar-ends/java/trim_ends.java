class Solution {
    public int minimumLength(String s) {
        int left = 0;
        int right = s.length() - 1;
        while (left < right && s.charAt(left) == s.charAt(right)) {
            char c = s.charAt(left);
            while (left <= right && s.charAt(left) == c) {
                left++; // remove the whole run from the front
            }
            while (right >= left && s.charAt(right) == c) {
                right--; // and from the back
            }
        }
        return right - left + 1;
    }
}
