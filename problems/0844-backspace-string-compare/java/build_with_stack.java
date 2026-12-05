class Solution {
    public boolean backspaceCompare(String s, String t) {
        return typed(s).equals(typed(t));
    }

    private String typed(String keys) {
        StringBuilder text = new StringBuilder(); // used as a stack of characters
        for (char c : keys.toCharArray()) {
            if (c != '#') {
                text.append(c);
            } else if (text.length() > 0) {
                text.deleteCharAt(text.length() - 1); // a backspace on empty text does nothing
            }
        }
        return text.toString();
    }
}
