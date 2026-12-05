class Solution {
    public String reverseOnlyLetters(String s) {
        Deque<Character> letters = new ArrayDeque<>();
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                letters.push(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            sb.append(Character.isLetter(c) ? letters.pop() : c); // letter positions receive the letters backwards
        }
        return sb.toString();
    }
}
