class Solution {
    public int maxSubstrings(String word) {
        int[] first = new int[26]; // first position of each letter since the last piece (-1: none)
        Arrays.fill(first, -1);
        int count = 0;
        for (int i = 0; i < word.length(); i++) {
            int c = word.charAt(i) - 'a';
            if (first[c] != -1 && i - first[c] + 1 >= 4) { // a piece from first[c] to i fits
                count++;
                Arrays.fill(first, -1); // start over after this piece
            } else if (first[c] == -1) {
                first[c] = i;
            }
        }
        return count;
    }
}
