class Solution {
    public char repeatedCharacter(String s) {
        boolean[] seen = new boolean[26];
        for (char c : s.toCharArray()) {
            if (seen[c - 'a']) {
                return c; // its second copy is the first second copy of any letter
            }
            seen[c - 'a'] = true;
        }
        return ' ';
    }
}
