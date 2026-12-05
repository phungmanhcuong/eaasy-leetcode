class Solution {
    public int[] vowelStrings(String[] words, int[][] queries) {
        String vowels = "aeiou";
        int n = words.length;
        int[] prefix = new int[n + 1]; // prefix[i]: good words among the first i
        for (int i = 0; i < n; i++) {
            String w = words[i];
            boolean good = vowels.indexOf(w.charAt(0)) >= 0 && vowels.indexOf(w.charAt(w.length() - 1)) >= 0;
            prefix[i + 1] = prefix[i] + (good ? 1 : 0);
        }
        int[] res = new int[queries.length];
        for (int q = 0; q < queries.length; q++) {
            res[q] = prefix[queries[q][1] + 1] - prefix[queries[q][0]];
        }
        return res;
    }
}
