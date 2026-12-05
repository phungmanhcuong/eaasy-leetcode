class Solution {
    public char kthCharacter(int k) {
        StringBuilder word = new StringBuilder("a");
        while (word.length() < k) {
            int len = word.length();
            for (int i = 0; i < len; i++) {
                char c = word.charAt(i);
                word.append(c == 'z' ? 'a' : (char) (c + 1)); // each letter one step forward
            }
        }
        return word.charAt(k - 1);
    }
}
