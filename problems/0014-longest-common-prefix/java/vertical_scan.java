class Solution {
    public String longestCommonPrefix(String[] strs) {
        String first = strs[0];
        for (int col = 0; col < first.length(); col++) {
            char c = first.charAt(col);
            for (String s : strs) {
                if (col == s.length() || s.charAt(col) != c) {
                    return first.substring(0, col); // this column breaks the prefix
                }
            }
        }
        return first;
    }
}
