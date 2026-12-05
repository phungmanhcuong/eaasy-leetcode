class Solution {
    public boolean canBeEqual(String s1, String s2) {
        for (int i = 0; i < 2; i++) { // positions i and i + 2 can swap
            char a = s1.charAt(i);
            char b = s1.charAt(i + 2);
            char c = s2.charAt(i);
            char d = s2.charAt(i + 2);
            boolean same = (a == c && b == d) || (a == d && b == c);
            if (!same) {
                return false;
            }
        }
        return true;
    }
}
