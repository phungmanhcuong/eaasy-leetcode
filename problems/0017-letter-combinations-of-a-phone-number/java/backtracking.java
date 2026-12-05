class Solution {
    private static final String[] LETTERS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        List<String> res = new ArrayList<>();
        if (!digits.isEmpty()) {
            build(digits, 0, new StringBuilder(), res);
        }
        return res;
    }

    private void build(String digits, int pos, StringBuilder cur, List<String> res) {
        if (pos == digits.length()) {
            res.add(cur.toString());
            return;
        }
        for (char c : LETTERS[digits.charAt(pos) - '0'].toCharArray()) {
            cur.append(c); // choose
            build(digits, pos + 1, cur, res); // explore
            cur.deleteCharAt(cur.length() - 1); // undo
        }
    }
}
