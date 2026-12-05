class Solution {
    public int longestPalindrome(String[] words) {
        Map<String, Integer> count = new HashMap<>();
        for (String w : words) {
            count.merge(w, 1, Integer::sum);
        }
        int length = 0;
        boolean middle = false; // a word like "aa" left over can sit in the centre
        for (Map.Entry<String, Integer> e : count.entrySet()) {
            String w = e.getKey();
            int c = e.getValue();
            String rev = "" + w.charAt(1) + w.charAt(0);
            if (w.equals(rev)) {
                length += c / 2 * 4; // pairs of "aa" go on both ends
                if (c % 2 == 1) {
                    middle = true;
                }
            } else if (w.compareTo(rev) < 0) { // count each word/reverse pair once
                length += Math.min(c, count.getOrDefault(rev, 0)) * 4;
            }
        }
        return length + (middle ? 2 : 0);
    }
}
