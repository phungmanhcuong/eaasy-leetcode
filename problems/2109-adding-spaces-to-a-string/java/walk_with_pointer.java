class Solution {
    public String addSpaces(String s, int[] spaces) {
        StringBuilder sb = new StringBuilder(s.length() + spaces.length);
        int k = 0;
        for (int i = 0; i < s.length(); i++) {
            if (k < spaces.length && spaces[k] == i) {
                sb.append(' '); // a space goes before this character
                k++;
            }
            sb.append(s.charAt(i));
        }
        return sb.toString();
    }
}
