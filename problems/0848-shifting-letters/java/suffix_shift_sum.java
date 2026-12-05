class Solution {
    public String shiftingLetters(String s, int[] shifts) {
        char[] chars = s.toCharArray();
        int total = 0; // sum of shifts[i..] modulo 26
        for (int i = chars.length - 1; i >= 0; i--) {
            total = (total + shifts[i]) % 26; // reduce at once: the raw sum would overflow
            chars[i] = (char) ('a' + (chars[i] - 'a' + total) % 26);
        }
        return new String(chars);
    }
}
