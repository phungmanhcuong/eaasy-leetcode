class Solution {
    public int possibleStringCount(String word) {
        int count = 1; // nothing went wrong
        for (int i = 1; i < word.length(); i++) {
            if (word.charAt(i) == word.charAt(i - 1)) {
                count++; // this extra copy could be the slip
            }
        }
        return count;
    }
}
