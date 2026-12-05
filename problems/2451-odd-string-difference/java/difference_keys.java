class Solution {
    public String oddString(String[] words) {
        Map<String, List<String>> groups = new HashMap<>(); // difference list -> words with it
        for (String w : words) {
            StringBuilder key = new StringBuilder();
            for (int i = 1; i < w.length(); i++) {
                key.append(w.charAt(i) - w.charAt(i - 1)).append(',');
            }
            groups.computeIfAbsent(key.toString(), k -> new ArrayList<>()).add(w);
        }
        for (List<String> g : groups.values()) {
            if (g.size() == 1) {
                return g.get(0); // the only word with its own pattern
            }
        }
        return "";
    }
}
