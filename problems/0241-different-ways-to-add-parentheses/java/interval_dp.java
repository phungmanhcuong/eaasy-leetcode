class Solution {
    public List<Integer> diffWaysToCompute(String expression) {
        // tokenise: numbers[i] op[i] numbers[i+1] ...
        List<Integer> numbers = new ArrayList<>();
        List<Character> ops = new ArrayList<>();
        int value = 0;
        for (char c : expression.toCharArray()) {
            if (Character.isDigit(c)) {
                value = value * 10 + (c - '0');
            } else {
                numbers.add(value);
                ops.add(c);
                value = 0;
            }
        }
        numbers.add(value);
        int n = numbers.size();
        // results[i][j]: every value of the sub-expression numbers[i..j]
        List<Integer>[][] results = new List[n][n];
        for (int i = 0; i < n; i++) {
            results[i][i] = List.of(numbers.get(i));
        }
        for (int len = 2; len <= n; len++) {
            for (int i = 0; i + len <= n; i++) {
                int j = i + len - 1;
                List<Integer> cur = new ArrayList<>();
                for (int k = i; k < j; k++) { // ops[k] joins numbers[i..k] and numbers[k+1..j]
                    char c = ops.get(k);
                    for (int a : results[i][k]) {
                        for (int b : results[k + 1][j]) {
                            cur.add(c == '+' ? a + b : c == '-' ? a - b : a * b);
                        }
                    }
                }
                results[i][j] = cur;
            }
        }
        return results[0][n - 1];
    }
}
