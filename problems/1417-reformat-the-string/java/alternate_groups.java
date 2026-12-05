class Solution {
    public String reformat(String s) {
        StringBuilder letters = new StringBuilder();
        StringBuilder digits = new StringBuilder();
        for (char c : s.toCharArray()) {
            (Character.isDigit(c) ? digits : letters).append(c);
        }
        if (Math.abs(letters.length() - digits.length()) > 1) {
            return ""; // the larger group would need two of its own next to each other
        }
        StringBuilder big = letters.length() >= digits.length() ? letters : digits;
        StringBuilder small = big == letters ? digits : letters;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < big.length(); i++) { // big, small, big, small, ...
            sb.append(big.charAt(i));
            if (i < small.length()) {
                sb.append(small.charAt(i));
            }
        }
        return sb.toString();
    }
}
