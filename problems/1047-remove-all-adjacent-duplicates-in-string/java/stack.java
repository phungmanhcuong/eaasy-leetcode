class Solution {
    public String removeDuplicates(String s) {
        StringBuilder stack = new StringBuilder(); // the characters that have survived so far
        for (char c : s.toCharArray()) {
            int last = stack.length() - 1;
            if (last >= 0 && stack.charAt(last) == c) {
                stack.deleteCharAt(last); // an adjacent equal pair disappears
            } else {
                stack.append(c);
            }
        }
        return stack.toString();
    }
}
