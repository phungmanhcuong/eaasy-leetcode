class Solution {
    public int compress(char[] chars) {
        int write = 0;
        int read = 0;
        while (read < chars.length) {
            char c = chars[read];
            int start = read;
            while (read < chars.length && chars[read] == c) {
                read++; // skip to the end of the run
            }
            chars[write++] = c;
            int length = read - start;
            if (length > 1) {
                for (char digit : Integer.toString(length).toCharArray()) {
                    chars[write++] = digit; // the count, one digit per cell
                }
            }
        }
        return write;
    }
}
