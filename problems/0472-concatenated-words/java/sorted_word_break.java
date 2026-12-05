class Solution {
    public List<String> findAllConcatenatedWordsInADict(String[] words) {
        String[] sorted = words.clone();
        Arrays.sort(sorted, (a, b) -> Integer.compare(a.length(), b.length())); // shorter words first
        Set<String> shorter = new HashSet<>(); // every word handled so far
        List<String> res = new ArrayList<>();
        for (String w : sorted) {
            if (canBuild(w, shorter)) {
                res.add(w);
            }
            shorter.add(w); // a concatenated word may itself be a building block of a longer one
        }
        return res;
    }

    /** Word break (problem 139): can w be split into words of the set? */
    private boolean canBuild(String w, Set<String> dict) {
        if (dict.isEmpty() || w.isEmpty()) {
            return false;
        }
        int n = w.length();
        boolean[] ok = new boolean[n + 1]; // ok[i]: the prefix of length i can be split
        ok[0] = true;
        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i && !ok[i]; j++) {
                ok[i] = ok[j] && dict.contains(w.substring(j, i));
            }
        }
        return ok[n];
    }
}
