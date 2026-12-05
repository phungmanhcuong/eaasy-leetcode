class Solution {
    public String minRemoveToMakeValid(String s) {
        StringBuilder first = new StringBuilder();
        int balance = 0;
        for (char c : s.toCharArray()) { // left to right: drop ')' that close nothing
            if (c == ')') {
                if (balance == 0) {
                    continue;
                }
                balance--;
            } else if (c == '(') {
                balance++;
            }
            first.append(c);
        }
        StringBuilder second = new StringBuilder();
        for (int i = first.length() - 1; i >= 0; i--) { // right to left: drop the last `balance` '('
            char c = first.charAt(i);
            if (c == '(' && balance > 0) {
                balance--;
                continue;
            }
            second.append(c);
        }
        return second.reverse().toString();
    }
}
