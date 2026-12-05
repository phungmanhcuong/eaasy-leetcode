class Solution {
    public boolean detectCapitalUse(String word) {
        int capitals = 0;
        for (char c : word.toCharArray()) {
            if (Character.isUpperCase(c)) {
                capitals++;
            }
        }
        return capitals == 0 // "leetcode"
                || capitals == word.length() // "USA"
                || (capitals == 1 && Character.isUpperCase(word.charAt(0))); // "Google"
    }
}
