class Solution {
    public String[] findWords(String[] words) {
        String[] rows = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        int[] rowMask = new int[3]; // each row as a 26-bit set of letters
        for (int r = 0; r < 3; r++) {
            for (char c : rows[r].toCharArray()) {
                rowMask[r] |= 1 << (c - 'a');
            }
        }
        List<String> res = new ArrayList<>();
        for (String w : words) {
            int mask = 0;
            for (char c : w.toLowerCase().toCharArray()) {
                mask |= 1 << (c - 'a');
            }
            for (int rm : rowMask) {
                if ((mask & rm) == mask) { // every letter of the word belongs to this row
                    res.add(w);
                    break;
                }
            }
        }
        return res.toArray(new String[0]);
    }
}
