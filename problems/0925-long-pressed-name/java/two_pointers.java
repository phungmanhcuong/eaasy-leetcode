class Solution {
    public boolean isLongPressedName(String name, String typed) {
        int i = 0; // next character of name to be matched
        for (int j = 0; j < typed.length(); j++) {
            if (i < name.length() && name.charAt(i) == typed.charAt(j)) {
                i++; // a regular key press
            } else if (j == 0 || typed.charAt(j) != typed.charAt(j - 1)) {
                return false; // neither the expected character nor a repeat of the previous one
            }
        }
        return i == name.length(); // the whole name was typed
    }
}
