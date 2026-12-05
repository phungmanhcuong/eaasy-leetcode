class Solution {
    private static final String[] LETTERS = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public List<String> letterCombinations(String digits) {
        if (digits.isEmpty()) {
            return new ArrayList<>();
        }
        List<String> level = new ArrayList<>();
        level.add(""); // one way to write nothing
        for (char d : digits.toCharArray()) {
            List<String> next = new ArrayList<>();
            for (String prefix : level) {
                for (char c : LETTERS[d - '0'].toCharArray()) {
                    next.add(prefix + c);
                }
            }
            level = next;
        }
        return level;
    }
}
