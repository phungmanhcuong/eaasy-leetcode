class Solution {
    public int numTilePossibilities(String tiles) {
        int[] count = new int[26];
        for (char c : tiles.toCharArray()) {
            count[c - 'A']++;
        }
        return extend(count);
    }

    /** Number of non-empty sequences that can be appended using the remaining tiles. */
    private int extend(int[] count) {
        int total = 0;
        for (int letter = 0; letter < 26; letter++) {
            if (count[letter] == 0) {
                continue;
            }
            count[letter]--; // use one tile of this letter as the next character
            total += 1 + extend(count); // the sequence that ends here, plus all longer ones
            count[letter]++;
        }
        return total;
    }
}
