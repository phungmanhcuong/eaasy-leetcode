class Solution {
    public boolean isLongPressedName(String name, String typed) {
        int i = 0;
        int j = 0;
        while (i < name.length() && j < typed.length()) {
            char c = name.charAt(i);
            if (typed.charAt(j) != c) {
                return false; // the runs carry different letters
            }
            int runName = 0;
            while (i < name.length() && name.charAt(i) == c) {
                i++;
                runName++;
            }
            int runTyped = 0;
            while (j < typed.length() && typed.charAt(j) == c) {
                j++;
                runTyped++;
            }
            if (runTyped < runName) {
                return false; // a key cannot be pressed fewer times than needed
            }
        }
        return i == name.length() && j == typed.length();
    }
}
