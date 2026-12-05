class Solution {
    public int maximumValue(String[] strs) {
        int best = 0;
        for (String s : strs) {
            boolean digits = s.chars().allMatch(Character::isDigit);
            best = Math.max(best, digits ? Integer.parseInt(s) : s.length()); // digits: the number; else the length
        }
        return best;
    }
}
