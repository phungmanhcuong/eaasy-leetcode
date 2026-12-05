class Solution {
    public String decodeMessage(String key, String message) {
        char[] table = new char[128];
        char next = 'a';
        for (char c : key.toCharArray()) {
            if (c != ' ' && table[c] == 0) {
                table[c] = next++; // the first time a letter appears, it gets the next plain letter
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char c : message.toCharArray()) {
            sb.append(c == ' ' ? ' ' : table[c]);
        }
        return sb.toString();
    }
}
