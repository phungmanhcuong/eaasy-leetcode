class Solution {
    public String lastSubstring(String s) {
        char largest = 'a';
        for (char c : s.toCharArray()) {
            if (c > largest) {
                largest = c;
            }
        }
        int best = -1;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != largest) {
                continue; // the answer starts with the largest letter
            }
            if (best < 0 || s.substring(i).compareTo(s.substring(best)) > 0) {
                best = i;
            }
        }
        return s.substring(best);
    }
}
