class Solution {
    public String mostCommonWord(String paragraph, String[] banned) {
        Set<String> excluded = new HashSet<>(Arrays.asList(banned));
        Map<String, Integer> count = new HashMap<>();
        String best = "";
        StringBuilder word = new StringBuilder();
        for (int i = 0; i <= paragraph.length(); i++) {
            char c = i < paragraph.length() ? paragraph.charAt(i) : ' '; // a final separator flushes the last word
            if (Character.isLetter(c)) {
                word.append(Character.toLowerCase(c));
            } else if (word.length() > 0) {
                String w = word.toString();
                word.setLength(0);
                if (!excluded.contains(w)) {
                    int k = count.merge(w, 1, Integer::sum);
                    if (k > count.getOrDefault(best, 0)) {
                        best = w;
                    }
                }
            }
        }
        return best;
    }
}
