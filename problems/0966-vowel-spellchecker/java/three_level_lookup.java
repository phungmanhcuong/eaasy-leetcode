class Solution {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> exact = new HashSet<>(Arrays.asList(wordlist));
        Map<String, String> byCase = new HashMap<>(); // lower-cased word -> first word with that spelling
        Map<String, String> byVowels = new HashMap<>(); // lower-cased, vowels masked -> first such word
        for (String word : wordlist) {
            String lower = word.toLowerCase();
            byCase.putIfAbsent(lower, word);
            byVowels.putIfAbsent(mask(lower), word);
        }
        String[] res = new String[queries.length];
        for (int i = 0; i < queries.length; i++) {
            String q = queries[i];
            String lower = q.toLowerCase();
            if (exact.contains(q)) {
                res[i] = q;
            } else if (byCase.containsKey(lower)) {
                res[i] = byCase.get(lower);
            } else {
                res[i] = byVowels.getOrDefault(mask(lower), "");
            }
        }
        return res;
    }

    private String mask(String lower) {
        StringBuilder sb = new StringBuilder();
        for (char c : lower.toCharArray()) {
            sb.append("aeiou".indexOf(c) >= 0 ? '*' : c);
        }
        return sb.toString();
    }
}
