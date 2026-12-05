class Solution {
    public boolean isSumEqual(String firstWord, String secondWord, String targetWord) {
        return value(firstWord) + value(secondWord) == value(targetWord);
    }

    private int value(String w) {
        int v = 0;
        for (char c : w.toCharArray()) {
            v = v * 10 + (c - 'a'); // each letter is a digit: a = 0, b = 1, ...
        }
        return v;
    }
}
