class Solution {
    public int vowelConsonantScore(String s) {
        int v = 0;
        int c = 0;
        for (char ch : s.toCharArray()) {
            if (!Character.isLetter(ch)) {
                continue; // spaces and digits do not count
            }
            if ("aeiou".indexOf(ch) >= 0) {
                v++;
            } else {
                c++;
            }
        }
        return c > 0 ? v / c : 0;
    }
}
