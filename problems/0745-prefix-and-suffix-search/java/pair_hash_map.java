class WordFilter {
    private final Map<String, Integer> best = new HashMap<>(); // "prefix#suffix" -> largest index

    public WordFilter(String[] words) {
        for (int index = 0; index < words.length; index++) {
            String w = words[index];
            for (int p = 1; p <= w.length(); p++) {
                for (int s = 0; s < w.length(); s++) {
                    best.put(w.substring(0, p) + "#" + w.substring(s), index); // later words overwrite earlier ones
                }
            }
        }
    }

    public int f(String pref, String suff) {
        return best.getOrDefault(pref + "#" + suff, -1);
    }
}
