class Solution {
    public List<String> generateParenthesis(int n) {
        List<List<String>> byPairs = new ArrayList<>();
        byPairs.add(List.of("")); // zero pairs: the empty string
        for (int k = 1; k <= n; k++) {
            List<String> cur = new ArrayList<>();
            // every string with k pairs is "(" + inside + ")" + after, with inside + after using k - 1 pairs
            for (int inside = 0; inside < k; inside++) {
                for (String a : byPairs.get(inside)) {
                    for (String b : byPairs.get(k - 1 - inside)) {
                        cur.add("(" + a + ")" + b);
                    }
                }
            }
            byPairs.add(cur);
        }
        return byPairs.get(n);
    }
}
