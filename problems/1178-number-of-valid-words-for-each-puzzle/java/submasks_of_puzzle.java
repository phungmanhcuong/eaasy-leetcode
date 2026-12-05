class Solution {
    public List<Integer> findNumOfValidWords(String[] words, String[] puzzles) {
        Map<Integer, Integer> count = new HashMap<>(); // set of letters (bit mask) -> number of words with it
        for (String w : words) {
            int mask = 0;
            for (char c : w.toCharArray()) {
                mask |= 1 << (c - 'a');
            }
            if (Integer.bitCount(mask) <= 7) { // a puzzle has only seven letters
                count.merge(mask, 1, Integer::sum);
            }
        }
        List<Integer> res = new ArrayList<>();
        for (String p : puzzles) {
            int first = 1 << (p.charAt(0) - 'a');
            int rest = 0; // the other six letters
            for (int i = 1; i < p.length(); i++) {
                rest |= 1 << (p.charAt(i) - 'a');
            }
            int total = 0;
            for (int sub = rest; ; sub = (sub - 1) & rest) { // every subset of the six letters
                total += count.getOrDefault(sub | first, 0); // plus the mandatory first letter
                if (sub == 0) {
                    break;
                }
            }
            res.add(total);
        }
        return res;
    }
}
