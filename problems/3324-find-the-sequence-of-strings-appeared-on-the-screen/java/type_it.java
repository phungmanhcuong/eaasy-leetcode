class Solution {
    public List<String> stringSequence(String target) {
        List<String> screens = new ArrayList<>();
        StringBuilder cur = new StringBuilder();
        for (char c : target.toCharArray()) {
            cur.append('a'); // key 1: add an 'a'
            screens.add(cur.toString());
            while (cur.charAt(cur.length() - 1) != c) {
                cur.setCharAt(cur.length() - 1, (char) (cur.charAt(cur.length() - 1) + 1)); // key 2: next letter
                screens.add(cur.toString());
            }
        }
        return screens;
    }
}
