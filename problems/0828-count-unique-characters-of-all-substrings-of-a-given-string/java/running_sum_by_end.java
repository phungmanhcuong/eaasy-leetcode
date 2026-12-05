class Solution {
    public int uniqueLetterString(String s) {
        int[] last = new int[26]; // last index of each letter
        int[] before = new int[26]; // the index before that
        Arrays.fill(last, -1);
        Arrays.fill(before, -1);
        long total = 0;
        long current = 0; // sum of unique-letter counts over the substrings ending at the current index
        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'A';
            // substrings starting after `last` gain this letter as unique: + (i - last)
            // substrings starting in (before, last] lose it as unique: - (last - before)
            current += (i - last[c]) - (last[c] - before[c]);
            total += current;
            before[c] = last[c];
            last[c] = i;
        }
        return (int) total;
    }
}
