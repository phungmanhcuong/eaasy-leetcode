class Solution {
    public boolean isValid(String word) {
        if (word.length() < 3) {
            return false;
        }
        boolean vowel = false;
        boolean consonant = false;
        for (char c : word.toCharArray()) {
            if (Character.isLetter(c)) {
                if ("aeiouAEIOU".indexOf(c) >= 0) {
                    vowel = true;
                } else {
                    consonant = true;
                }
            } else if (!Character.isDigit(c)) {
                return false; // not a letter or a digit
            }
        }
        return vowel && consonant;
    }
}
