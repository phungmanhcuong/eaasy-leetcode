class Solution {
    public int calculate(String s) {
        int result = 0; // sum of all terms that are finished
        int term = 0; // the current term (a product/quotient), with its sign
        int number = 0;
        char op = '+'; // the operator in front of the number being read
        for (int i = 0; i <= s.length(); i++) {
            char c = i < s.length() ? s.charAt(i) : '+'; // a final '+' flushes the last number
            if (c == ' ') {
                continue;
            }
            if (Character.isDigit(c)) {
                number = number * 10 + (c - '0');
                continue;
            }
            // c is an operator: the number before it is complete, apply the operator that preceded it
            switch (op) {
                case '+' -> {
                    result += term; // the previous term is finished
                    term = number;
                }
                case '-' -> {
                    result += term;
                    term = -number;
                }
                case '*' -> term *= number;
                default -> term /= number; // Java truncates towards zero, as required
            }
            op = c;
            number = 0;
        }
        return result + term;
    }
}
