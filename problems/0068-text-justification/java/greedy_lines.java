class Solution {
    public List<String> fullJustify(String[] words, int maxWidth) {
        List<String> res = new ArrayList<>();
        int i = 0;
        while (i < words.length) {
            // 1. take as many words as fit with one space between them: words[i..j-1]
            int j = i;
            int letters = 0;
            while (j < words.length && letters + words[j].length() + (j - i) <= maxWidth) {
                letters += words[j++].length();
            }
            int gaps = j - i - 1;
            StringBuilder line = new StringBuilder();
            if (j == words.length || gaps == 0) {
                // 2a. last line, or a single word: left-justified, padded on the right
                for (int k = i; k < j; k++) {
                    if (k > i) {
                        line.append(' ');
                    }
                    line.append(words[k]);
                }
                line.append(" ".repeat(maxWidth - line.length()));
            } else {
                // 2b. spread the spaces; the first `extra` gaps get one more
                int spaces = maxWidth - letters;
                int each = spaces / gaps;
                int extra = spaces % gaps;
                for (int k = i; k < j; k++) {
                    line.append(words[k]);
                    if (k < j - 1) {
                        line.append(" ".repeat(each + (k - i < extra ? 1 : 0)));
                    }
                }
            }
            res.add(line.toString());
            i = j;
        }
        return res;
    }
}
