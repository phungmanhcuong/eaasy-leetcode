class Solution {
    public int wordCount(String[] startWords, String[] targetWords) {
        Set<Integer> starts = new HashSet<>();
        for (String w : startWords) {
            starts.add(mask(w));
        }
        int count = 0;
        for (String t : targetWords) {
            int m = mask(t);
            for (char c : t.toCharArray()) {
                if (starts.contains(m ^ (1 << (c - 'a')))) { // t without this letter is a start word
                    count++;
                    break;
                }
            }
        }
        return count;
    }

    private int mask(String w) {
        int m = 0;
        for (char c : w.toCharArray()) {
            m |= 1 << (c - 'a');
        }
        return m;
    }
}
