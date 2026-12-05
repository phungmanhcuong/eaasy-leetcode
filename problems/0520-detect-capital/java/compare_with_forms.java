class Solution {
    public boolean detectCapitalUse(String word) {
        String upper = word.toUpperCase();
        String lower = word.toLowerCase();
        String capitalised = upper.charAt(0) + lower.substring(1);
        return word.equals(upper) || word.equals(lower) || word.equals(capitalised);
    }
}
