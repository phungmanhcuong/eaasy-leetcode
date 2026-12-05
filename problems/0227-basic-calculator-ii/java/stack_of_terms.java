class Solution {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>(); // the signed terms; their sum is the answer
        int number = 0;
        char op = '+';
        for (int i = 0; i <= s.length(); i++) {
            char c = i < s.length() ? s.charAt(i) : '+';
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c)) {
                number = number * 10 + (c - '0');
                continue;
            }
            switch (op) {
                case '+' -> stack.push(number);
                case '-' -> stack.push(-number);
                case '*' -> stack.push(stack.pop() * number); // binds tighter: combine with the last term
                default -> stack.push(stack.pop() / number);
            }
            op = c;
            number = 0;
        }
        int result = 0;
        for (int term : stack) {
            result += term;
        }
        return result;
    }
}
