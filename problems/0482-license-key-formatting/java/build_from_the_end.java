class Solution {
    public String licenseKeyFormatting(String s, int k) {
        StringBuilder sb = new StringBuilder();
        int inGroup = 0; // characters written in the current group
        for (int i = s.length() - 1; i >= 0; i--) {
            char c = s.charAt(i);
            if (c == '-') {
                continue;
            }
            if (inGroup == k) { // the group is full and another character follows: close it
                sb.append('-');
                inGroup = 0;
            }
            sb.append(Character.toUpperCase(c));
            inGroup++;
        }
        return sb.reverse().toString();
    }
}
