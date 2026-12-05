class Solution {
    public boolean isValid(String s) {
        char[] stack = new char[s.length()];
        int size = 0;
        for (char ch : s.toCharArray()) {
            if (ch == 'c') {
                if (size < 2 || stack[size - 1] != 'b' || stack[size - 2] != 'a') {
                    return false; // a c must close an "ab" that is directly below it
                }
                size -= 2; // "abc" disappears
            } else {
                stack[size++] = ch;
            }
        }
        return size == 0;
    }
}
