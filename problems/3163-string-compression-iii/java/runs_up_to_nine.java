class Solution {
    public String compressedString(String word) {
        StringBuilder sb = new StringBuilder();
        int i = 0;
        while (i < word.length()) {
            char c = word.charAt(i);
            int j = i;
            while (j < word.length() && word.charAt(j) == c && j - i < 9) {
                j++; // a run of at most 9
            }
            sb.append(j - i).append(c);
            i = j;
        }
        return sb.toString();
    }
}
