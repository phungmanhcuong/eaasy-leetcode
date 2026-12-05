class Solution {
    public List<String> getWordsInLongestSubsequence(String[] words, int[] groups) {
        int n = words.length;
        int[] best = new int[n]; // longest valid list ending at word i
        int[] prev = new int[n]; // the word before i in that list (-1 = none)
        int end = 0;
        for (int i = 0; i < n; i++) {
            best[i] = 1;
            prev[i] = -1;
            for (int j = 0; j < i; j++) {
                if (groups[j] != groups[i] && oneLetterApart(words[j], words[i]) && best[j] + 1 > best[i]) {
                    best[i] = best[j] + 1;
                    prev[i] = j;
                }
            }
            if (best[i] > best[end]) {
                end = i;
            }
        }
        LinkedList<String> res = new LinkedList<>();
        for (int i = end; i != -1; i = prev[i]) {
            res.addFirst(words[i]); // walk back along the remembered words
        }
        return res;
    }

    private boolean oneLetterApart(String a, String b) {
        if (a.length() != b.length()) {
            return false;
        }
        int diff = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                diff++;
            }
        }
        return diff == 1;
    }
}
