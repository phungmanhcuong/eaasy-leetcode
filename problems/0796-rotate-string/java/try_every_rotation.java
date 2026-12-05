class Solution {
    public boolean rotateString(String s, String goal) {
        int n = s.length();
        if (n != goal.length()) {
            return false;
        }
        for (int shift = 0; shift < n; shift++) {
            int i = 0;
            while (i < n && s.charAt((shift + i) % n) == goal.charAt(i)) {
                i++; // compare without building the rotated string
            }
            if (i == n) {
                return true;
            }
        }
        return false;
    }
}
