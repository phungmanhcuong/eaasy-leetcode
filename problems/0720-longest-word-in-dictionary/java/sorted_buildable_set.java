class Solution {
    public String longestWord(String[] words) {
        String[] sorted = words.clone();
        Arrays.sort(sorted); // alphabetical: every prefix comes before the longer word
        Set<String> buildable = new HashSet<>();
        buildable.add("");
        String best = "";
        for (String w : sorted) {
            if (buildable.contains(w.substring(0, w.length() - 1))) {
                buildable.add(w);
                if (w.length() > best.length()) { // strictly longer: among equal lengths the first (smallest) stays
                    best = w;
                }
            }
        }
        return best;
    }
}
