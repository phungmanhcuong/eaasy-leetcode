class Solution {
    public int removeAlmostEqualCharacters(String word) {
        int changes = 0;
        int i = 1;
        while (i < word.length()) {
            if (Math.abs(word.charAt(i) - word.charAt(i - 1)) <= 1) {
                changes++; // change word[i]; it now differs from both neighbours
                i += 2; // the pair (i, i + 1) is fixed too
            } else {
                i++;
            }
        }
        return changes;
    }
}
