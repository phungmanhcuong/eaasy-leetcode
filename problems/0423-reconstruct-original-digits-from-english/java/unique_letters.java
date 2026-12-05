class Solution {
    public String originalDigits(String s) {
        int[] letters = new int[26];
        for (char c : s.toCharArray()) {
            letters[c - 'a']++;
        }
        int[] count = new int[10];
        // letters that occur in exactly one digit word
        count[0] = letters['z' - 'a']; // zero
        count[2] = letters['w' - 'a']; // two
        count[4] = letters['u' - 'a']; // four
        count[6] = letters['x' - 'a']; // six
        count[8] = letters['g' - 'a']; // eight
        // letters that become unique once the digits above are accounted for
        count[3] = letters['h' - 'a'] - count[8]; // h: three, eight
        count[5] = letters['f' - 'a'] - count[4]; // f: five, four
        count[7] = letters['s' - 'a'] - count[6]; // s: seven, six
        count[1] = letters['o' - 'a'] - count[0] - count[2] - count[4]; // o: one, zero, two, four
        count[9] = letters['i' - 'a'] - count[5] - count[6] - count[8]; // i: nine, five, six, eight
        StringBuilder sb = new StringBuilder();
        for (int d = 0; d < 10; d++) {
            for (int k = 0; k < count[d]; k++) {
                sb.append((char) ('0' + d));
            }
        }
        return sb.toString();
    }
}
