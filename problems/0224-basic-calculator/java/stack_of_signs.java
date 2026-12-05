class Solution {
    public int calculate(String s) {
        Deque<Integer> stack = new ArrayDeque<>(); // for each open parenthesis: the sum before it, then the sign in front of it
        int result = 0; // sum of the current parenthesis level so far
        int sign = 1; // sign of the number or group that comes next
        int number = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isDigit(c)) {
                number = number * 10 + (c - '0');
            } else if (c == '+' || c == '-') {
                result += sign * number; // the number before this operator is complete
                number = 0;
                sign = c == '+' ? 1 : -1;
            } else if (c == '(') {
                stack.push(result); // save the outer state and start a fresh sum for the group
                stack.push(sign);
                result = 0;
                sign = 1;
            } else if (c == ')') {
                result += sign * number; // finish the group's last number
                number = 0;
                result = stack.pop() * result + stack.pop(); // (sign in front of the group) * group + sum before it
            }
        }
        return result + sign * number;
    }
}
