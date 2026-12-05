class Solution {
    public List<List<String>> wordSquares(String[] words) {
        int n = words.length;
        List<List<String>> res = new ArrayList<>();
        for (int a = 0; a < n; a++) { // top
            for (int b = 0; b < n; b++) { // left
                for (int c = 0; c < n; c++) { // right
                    for (int e = 0; e < n; e++) { // bottom
                        if (a == b || a == c || a == e || b == c || b == e || c == e) {
                            continue; // four different words
                        }
                        String top = words[a];
                        String left = words[b];
                        String right = words[c];
                        String bottom = words[e];
                        if (top.charAt(0) == left.charAt(0) && top.charAt(3) == right.charAt(0)
                                && bottom.charAt(0) == left.charAt(3) && bottom.charAt(3) == right.charAt(3)) {
                            res.add(List.of(top, left, right, bottom)); // the four corners match
                        }
                    }
                }
            }
        }
        res.sort((x, y) -> {
            for (int i = 0; i < 4; i++) {
                int cmp = x.get(i).compareTo(y.get(i));
                if (cmp != 0) {
                    return cmp;
                }
            }
            return 0;
        });
        return res;
    }
}
