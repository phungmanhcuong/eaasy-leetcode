class Solution {
    public String[] findWords(String[] words) {
        int[] row = new int[26];
        String[] rows = {"qwertyuiop", "asdfghjkl", "zxcvbnm"};
        for (int r = 0; r < rows.length; r++) {
            for (char c : rows[r].toCharArray()) {
                row[c - 'a'] = r;
            }
        }
        List<String> res = new ArrayList<>();
        for (String w : words) {
            String lower = w.toLowerCase();
            int first = row[lower.charAt(0) - 'a'];
            boolean ok = true;
            for (int i = 1; i < lower.length() && ok; i++) {
                ok = row[lower.charAt(i) - 'a'] == first;
            }
            if (ok) {
                res.add(w);
            }
        }
        return res.toArray(new String[0]);
    }
}
