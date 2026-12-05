class Solution {
    public int lengthOfLastWord(String s) {
        String[] words = s.trim().split(" +"); // one or more spaces between words
        return words[words.length - 1].length();
    }
}
