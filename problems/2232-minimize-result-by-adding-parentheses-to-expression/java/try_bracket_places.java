class Solution {
    public String minimizeResult(String expression) {
        int plus = expression.indexOf('+');
        String left = expression.substring(0, plus);
        String right = expression.substring(plus + 1);
        long best = Long.MAX_VALUE;
        String answer = "";
        for (int i = 0; i < left.length(); i++) { // '(' before left[i]
            for (int j = 1; j <= right.length(); j++) { // ')' after right[j - 1]
                long a = i == 0 ? 1 : Long.parseLong(left.substring(0, i)); // nothing in front counts as 1
                long b = Long.parseLong(left.substring(i));
                long c = Long.parseLong(right.substring(0, j));
                long d = j == right.length() ? 1 : Long.parseLong(right.substring(j));
                long value = a * (b + c) * d;
                if (value < best) {
                    best = value;
                    answer = left.substring(0, i) + "(" + left.substring(i) + "+" + right.substring(0, j) + ")"
                        + right.substring(j);
                }
            }
        }
        return answer;
    }
}
