class Solution {
    public String replaceWords(List<String> dictionary, String sentence) {
        Set<String> roots = new HashSet<>(dictionary);
        int longest = 0;
        for (String r : dictionary) {
            longest = Math.max(longest, r.length());
        }
        StringBuilder sb = new StringBuilder();
        for (String word : sentence.split(" ")) {
            if (sb.length() > 0) {
                sb.append(' ');
            }
            String replacement = word;
            for (int len = 1; len <= Math.min(longest, word.length()); len++) { // shortest prefix first
                if (roots.contains(word.substring(0, len))) {
                    replacement = word.substring(0, len);
                    break;
                }
            }
            sb.append(replacement);
        }
        return sb.toString();
    }
}
