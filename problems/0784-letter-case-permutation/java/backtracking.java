class Solution {
    private final List<String> res = new ArrayList<>();

    public List<String> letterCasePermutation(String s) {
        build(s.toCharArray(), 0);
        return res;
    }

    private void build(char[] chars, int i) {
        if (i == chars.length) {
            res.add(new String(chars));
            return;
        }
        if (Character.isLetter(chars[i])) {
            chars[i] = Character.toLowerCase(chars[i]);
            build(chars, i + 1);
            chars[i] = Character.toUpperCase(chars[i]);
            build(chars, i + 1);
        } else {
            build(chars, i + 1); // a digit: nothing to choose
        }
    }
}
